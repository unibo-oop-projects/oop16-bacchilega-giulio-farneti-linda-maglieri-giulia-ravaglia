package controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import javax.swing.SwingUtilities;

import controller.setting.MovesActive;
import controller.setting.MovesDisabled;
import controller.setting.PossibleMoves;
import controller.setting.ThreatActive;
import controller.setting.ThreatDisabled;
import controller.setting.ThreatPawns;
import controller.setting.Time;
import controller.setting.TimeActive;
import controller.setting.TimeDisabled;
import javafx.stage.Stage;
import model.Chessboard;
import model.GameLogic;
import model.Memento;
import model.MementoImpl;
import model.Movement;
import utilities.Castling;
import utilities.Pair;
import utilities.Players;
import view.BoardLayout;
import view.Chess;
import view.PawnsRemoved;
import model.utilities.pawns.*;

public class ControllerImp implements Controller{
	
	private static ControllerImp CONTROLLER = null;
	private static final GameLogic GL = GameLogic.getLog();
	private static final Chessboard CH = Chessboard.getLog();
	private static final Chess VIEW = Chess.getLog();
	private static final Memento MEM = MementoImpl.getLog();
	
	private PossibleMoves absMove = new MovesDisabled();
	private ThreatPawns absThreat = new ThreatDisabled();
	private Time absTime = new TimeDisabled();
	
	private Set<Pair<Integer,Integer>> possibleMoves;
	private Map<Players,Set<Pair<Pawn,Integer>>> eatenPawn = new HashMap<>(); //associa a ogni giocatore la lista dei suoi pezzi mangiati
	//private List<Map<Players , Pair<List<Pawn>,List<Pawn>> > > imm = new ArrayList<>(); //in each position in this list there is a map that rappresent the image of the game at
	//the game for each player in each turn. there are 2 list for each Player, the first rapresent his Pawn on chessboard and the second list rapresent his eaten Pawn
	private Pawn selectedPawn ;
	private Castling type;
	//private int turnoAttuale=1;/*il massimo turno al quale si è arrivati*/
	private int turno=0;/*il turno con il quale si naviga tra i turni passati*/
	
	private Rook storedRook; //campi per l'undo
	private List<Pair<Pawn, Pair<Integer,Integer>>> storedList = new ArrayList<>();
        private Pair<Integer, Integer> storedRookPosition;
	
	private boolean seePossibleMove=false; /*campi per vedere se è attivo il tempo/le mosse possibili/pedine minacciate/suoni*/
	private boolean seeThreatPawn=false;
	private boolean sound=false;
	private boolean timeGame=false;
	
	
	private ControllerImp(){/*costruttore privato*/
		GL.setKingObservers();		
		this.eatenPawn.put(GL.getActualPlayer(), new TreeSet<>(new PawnComparator()));
		this.eatenPawn.put(Players.opposite() , new TreeSet<>(new PawnComparator()));
	}
	
	//public void timeIsUp(){}
	
	public boolean getMoves(){
		return this.seePossibleMove;
	}
	public boolean getThreat(){
		return this.seeThreatPawn;
	}
	public boolean getSound(){
		return this.sound;
	}
	public boolean getTime(){
		return this.timeGame;
	}
	
	
	public void timeCheck(){
		this.timeGame = activeDeactive(this.timeGame);
		if(timeGame){
			SwingUtilities.invokeLater(new Runnable () {  
		        public void run() {
		        	absTime = new TimeActive();  
		        }  
			}); 
		}else{
			absTime = new TimeDisabled();
		}
		
	}
	
	public void movesCheck(){
	        System.out.println("ivocato moves check");
		this.seePossibleMove = activeDeactive(this.seePossibleMove);
		absMove = this.seePossibleMove ? new MovesActive() : new MovesDisabled();	
	}
	
	public void soundsCheck(){
		
		this.sound = activeDeactive(this.sound);
		
	}
	
	public void threatCheck(){	
		System.out.println("ivocato threat check");
	    seeThreatPawn=activeDeactive(this.seeThreatPawn);	
		absThreat = this.seeThreatPawn ? new ThreatActive() :  new ThreatDisabled();	
	}
	
	private boolean activeDeactive(boolean b){
		return  !b; 
	}
	
	public void gameStart(){/*metodo chiamato dalla view quando bisogna stampare i pezzi*/
		
		BoardLayout.getLog().start();
		//VIEW.setPawnsIntoChessBoard(CH.getMapOfPlayers());
	}
	
	
	public void onChessboardHit(Pair<Integer,Integer> hit){
		if((isSelectedPawn() &&( (!CH.isEmpty(hit) && !(GL.getActualPlayer().equals( CH.getPawnByCoordinate(hit).getPlayer()))) || (CH.isEmpty(hit)) ))){			
			move(hit); // SE UN pezzo era selezionato e ne ho scelto uno non mio o una casella vuota	
		}else{ //nessun pezzo era selezionato O 
			if(!CH.isEmpty(hit)){	 //la casella contiene un pezzo
				if (CH.getPawnByCoordinate(hit).getPlayer().equals(GL.getActualPlayer()) ){  //il pezzo è del giocatore attuale
					VIEW.repaintTable();
					this.selectedPawn=CH.getPawnByCoordinate(hit); //lo seleziono
					
					getPossibleMoves(hit); //ritorno le mosse possibili
					
					absMove.checkPossibleMoves(this.possibleMoves);
				}
			}else{ //la caselle non contiene un pezzo
				selectedPawn=null;
				this.possibleMoves=null;
			}	
		}
	}//CONTROLLARE BENE QUANDO è SCACCO MATTO
	
	private void move(Pair<Integer,Integer> endPosition){ //muove il pezzo se può muovere
		if(canMove(selectedPawn.getActualPosition(),endPosition)){
			if(!CH.isEmpty(endPosition)){ /*mangia una pedina */					
				eatPawn(endPosition);			
			}
			if(isKing() && isCastling(endPosition)){ /*controllare che is castling non venga fatto se is king da false;*/
				/*deve fare l arrocco*/
				castling(endPosition);
			}else{
				
				VIEW.setNextMove(selectedPawn, selectedPawn.getActualPosition() , endPosition);// fa muovere la pedina nella view
				VIEW.repaintTable();
				
				//List<Pair<Pawn,Pair<Integer,Integer>>> mem = new ArrayList<>();
				//Mem.add(new Pair(selectedPawn, selectedPawn.getActualPosition()));
				this.storedList.add(new Pair<>(selectedPawn, selectedPawn.getActualPosition()));
				MEM.setNewMovements(this.storedList); //tiene traccia nel memento
				
				GL.setNextMove(selectedPawn, endPosition);//muove la pedina nel model
				
				if(isPawnOnLimit()){
					VIEW.changePawnWith();
				}
				
				/*controllare che la il programma passi di qui dopo che ha sostituito il pedone*/
						
						
			}
			
			changeTurn();
		}else{
			selectedPawn=null;
			VIEW.repaintTable();
		}
	}
	
	public void pawnPromotion(PawnTypes type){
		
		GL.setPawnInLimit(selectedPawn, type, selectedPawn.getActualPosition() );
		MEM.setNewPawnAdded(CH.getPawnByCoordinate(selectedPawn.getActualPosition()), selectedPawn.getActualPosition());
		VIEW.reset();
		VIEW.setPawnsIntoChessBoard(CH.getMapOfPlayers());
		
	}
	
	public void undoMove(){
		if(turno>0 && !this.timeGame){
		        VIEW.repaintTable();
			Pair<Pawn, Pair<Integer, Integer>> removedPawn = null;
			Pair<Pawn, Pair<Integer, Integer>> addedPawn = null;
			List<Pair<Pawn, Pair<Pair<Integer,Integer>, Pair<Integer,Integer>>>> lastMoved = MEM.getLast();
			addedPawn = MEM.getAddedPawn();
			removedPawn = MEM.getRemovedPawn();
	     
			for (Pair<Pawn, Pair<Pair<Integer,Integer>, Pair<Integer,Integer>>> p : lastMoved){
				VIEW.setNextMove(p.getX(), p.getX().getActualPosition(), p.getY().getX());
				GL.restoreMoves(p.getX(), p.getY().getX());
			}
			if (removedPawn != null){
				GL.putRemovedPawn(removedPawn.getX(), removedPawn.getY());
				removePawnFromEaten(removedPawn.getX());
				
				PawnsRemoved.getLog().pawnsDisplay(eatenPawn);//scommentareeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee
			}
			if(addedPawn != null){
				GL.removeAddedPawn(addedPawn.getX(), addedPawn.getY());
			}
			
			changeTurn();
			turno-=2;
			VIEW.setPawnsIntoChessBoard(CH.getMapOfPlayers());
	    
			
			this.storedList = new ArrayList<>();
			this.storedRook = null;
			this.storedRookPosition = null;
		}
		
	}
	
	private void removePawnFromEaten(Pawn removedPawn){
            //Map<Players,Set<Pair<Pawn,Integer>>> eatenPawnCopy = new HashMap<>(eatenPawn);
            
            Set<Pair<Pawn,Integer>> setp1 = new HashSet<>(eatenPawn.get(Players.playerWhite));
            Set<Pair<Pawn,Integer>> setp2 = new HashSet<>(eatenPawn.get(Players.playerBlack));
           
            if(GL.getActualPlayer().equals(Players.playerWhite)){
           
                for(Pair<Pawn,Integer> pw : eatenPawn.get(Players.playerWhite)){
                    if(removedPawn.compare(pw.getX().getType())){
                        
                        if(pw.getY()>1){
                            setp1.remove(pw);                      
                            setp1.add(new Pair<>(pw.getX(), pw.getY()-1));
                        }else{
                            setp1.remove(pw);
                        }
                    }       
                 }
              }else{
                for(Pair<Pawn,Integer> pw : eatenPawn.get(Players.playerBlack)){
                    if(removedPawn.compare(pw.getX().getType())){
                        
                        if(pw.getY()>1){
                            setp2.remove(pw);                      
                            setp2.add(new Pair<>(pw.getX(), pw.getY()-1));
                        }else{
                            setp2.remove(pw);
                        }
                    }
                }
                
            }
            eatenPawn.get(Players.playerWhite).removeAll(eatenPawn.get(Players.playerWhite));
            eatenPawn.get(Players.playerBlack).removeAll(eatenPawn.get(Players.playerBlack));
           
            eatenPawn.get(Players.playerWhite).addAll(setp1);
            eatenPawn.get(Players.playerBlack).addAll(setp2);
            
	    /* for(Pair<Pawn,Integer> pw : eatenPawn.get(GL.getActualPlayer())){
	        if(removedPawn.getX().equals(pw.getX())){      //seleziona il pezzo giusto
	            if(pw.getY()>1){
                        eatenPawn.get(Players.opposite()).remove(pw);
                        eatenPawn.get(Players.opposite()).add(new Pair<>(pw.getX(),pw.getY()-1));
	            }else{
	                eatenPawn.get(Players.opposite()).remove(pw);
	            }         
	        }
	    }*/
	}
	
	
	private boolean isPawnOnLimit(){
		if (selectedPawn.compare(PawnTypes.SimplePawn)){
			if (((SimplePawn)selectedPawn).checkChange() ){
				return true;
			}
		}
		return false;
		
	}
	
	private void castling(Pair<Integer,Integer> endPosition){
		
		this.storedRook=(Rook) CH.getPawnByCoordinate(((King)selectedPawn).getCastlingReference().get(GL.getCastlingMoves(selectedPawn.getPlayer()).get(endPosition)).getY());
		this.storedRookPosition = this.storedRook.getActualPosition();
		this.storedList.add(new Pair<>(selectedPawn,selectedPawn.getActualPosition()));
		this.storedList.add(new Pair<>(this.storedRook,storedRookPosition));
		MEM.setNewMovements(storedList);
		
		GL.setCastling(this.type, (King)selectedPawn);
		GL.setNextMove(selectedPawn, endPosition);
		
		VIEW.reset();
		VIEW.repaintTable();
		VIEW.setPawnsIntoChessBoard(CH.getMapOfPlayers());
	}
	
	private boolean isKing(){
		return this.selectedPawn.compare(PawnTypes.King);
	}
	
	
	private boolean isCastling(Pair<Integer,Integer> endPosition){
		Map<Pair<Integer,Integer>,Castling> castling = new HashMap<>(GL.getCastlingMoves(GL.getActualPlayer())); 
		for(Pair<Integer,Integer> pos : castling.keySet()){
			if(pos.equals(endPosition)){
				this.type=castling.get(pos);
				return true;
			}		
		}
		return false;
	}
	
	
	private void eatPawn(Pair<Integer,Integer> endPosition){
		
		Pawn eaten = CH.getPawnByCoordinate(endPosition);
		
		addPawnInEaten(eaten);
		
		System.out.println(eatenPawn);
		PawnsRemoved.getLog().pawnsDisplay(eatenPawn); //scommentareeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee
	
		MEM.setNewRemoved(CH.getPawnByCoordinate(endPosition), endPosition);
		CH.removePawn(endPosition, Players.opposite());//notifico il model
		
		VIEW.removePawn(endPosition);//notifico la view		
	}
	
	private void addPawnInEaten(Pawn eaten){
	    boolean isInp1 = false;
	    boolean isInp2 = false;
	    //System.out.println("..."+eatenPawn.get(Players.opposite()));
	    //Map<Players,Set<Pair<Pawn,Integer>>> eatenPawnCopy = new HashMap<>(eatenPawn);
	    
	    Set<Pair<Pawn,Integer>> setp1 = new HashSet<>(eatenPawn.get(Players.playerWhite));
	    Set<Pair<Pawn,Integer>> setp2 = new HashSet<>(eatenPawn.get(Players.playerBlack));
	   
	    if(GL.getActualPlayer().equals(Players.playerBlack)){
	   
	        for(Pair<Pawn,Integer> pw : eatenPawn.get(Players.playerWhite)){
	            if(eaten.compare(pw.getX().getType())){
	                isInp1 = true;
	                setp1.remove(pw);
	                setp1.add(new Pair<>(pw.getX(), pw.getY()+1));
	            }
	        }
	        if(!isInp1){
	            setp1.add(new Pair<>(eaten,1));
	        }
	   
	    }else{
	        for(Pair<Pawn,Integer> pw : eatenPawn.get(Players.playerBlack)){
	            if(eaten.compare(pw.getX().getType())){
                        isInp2 = true;
                        setp2.remove(pw);
                        setp2.add(new Pair<>(pw.getX(), pw.getY()+1));
                    }
                }
	        if(!isInp2){
	            setp2.add(new Pair<>(eaten,1));
	        }
	    }
	    eatenPawn.get(Players.playerWhite).removeAll(eatenPawn.get(Players.playerWhite));
	    eatenPawn.get(Players.playerBlack).removeAll(eatenPawn.get(Players.playerBlack));
	   
	    eatenPawn.get(Players.playerWhite).addAll(setp1);
            eatenPawn.get(Players.playerBlack).addAll(setp2);
	    
	        
	}
	        
	        
	        
	        
	    /*    
	    for(Pair<Pawn,Integer> pw : eatenPawnCopy.get(Players.opposite())){
                if(eaten.compare(pw.getX().getType())){ //il pezzo è gia all'interno
                    isIn=true;
                    //System.out.println("2 volta");
                    eatenPawn.get(Players.opposite()).remove(pw);
                    eatenPawn.get(Players.opposite()).add(new Pair<>(pw.getX(),pw.getY()+1));
                }  
            }
            if(!isIn){
                //System.out.println("1 volta");
                eatenPawn.get(Players.opposite()).add(new Pair<>(eaten,1));
            }*/
	

	
	private void changeTurn(){
		/*
		if(this.turno != this.turnoAttuale){
			this.turnoAttuale=this.turno;	
		}
		*//*
		Map<Players,Pair<List<Pawn>,List<Pawn>>> imageTurn = new HashMap(); salvo l'immagine del giocatore1 	
		imageTurn.put( GL.getActualPlayer() , new Pair( CH.getMapOfPlayers().get(GL.getActualPlayer()) , eatenPawn.get(GL.getActualPlayer()) ) )  ;
		imm.add(imageTurn);
		*/
		this.storedList = new ArrayList<>();
		
		
		
		if(GL.isOppositePlayerUnderCheck()){
			VIEW.checkMated(GL.getActualPlayer());
		}
		if(turno==0){
			absTime.startTimer();
		}else{
			absTime.stopTimer();
		}
		
		GL.changePlayer();	
		VIEW.actualTurn(GL.getActualPlayer());	
		this.turno++;
		
		if(GL.isCheckMate()){  /*SCACCO MATTO va contollato dopo che cambio il turno*/
			VIEW.checkMate(GL.getActualPlayer());
			/*qualcosa finita la partita*/
		}
		
		absThreat.viewThreatPawn(CH.threatenedPawnsInCoordinates());//eventualmente da aggiungere anche nel onChessboardHit
		
		this.selectedPawn = null;	
	}
	
	private boolean canMove(Pair<Integer,Integer> startPosition , Pair<Integer,Integer> endPosition){
		return (possibleMoves.contains(endPosition));	
	}
	
	
	private void getPossibleMoves(Pair<Integer,Integer> position){
		possibleMoves =  new HashSet<>(GL.getPossibleMoves(position));
	}
	
	private boolean isSelectedPawn(){
		return selectedPawn!=null;
	}
	
	public void newGame(){
	           GL.resetGame();
	           this.seePossibleMove=false;
	           this.seeThreatPawn=false;
	           this.sound=false;
	           this.timeGame=false;
	           this.absMove = new MovesDisabled();
	           this.absThreat = new ThreatDisabled();
	           this.absTime = new TimeDisabled();
	           this.storedRook=null;
	           this.storedList=new ArrayList<>();
	           this.storedRookPosition=null;
	           this.turno = 0;
	           this.selectedPawn=null;
	           this.type=null;
	           this.possibleMoves=null;
	           this.eatenPawn=new HashMap<>();
	           this.eatenPawn.put(GL.getActualPlayer(), new TreeSet<>(new PawnComparator()));
	           this.eatenPawn.put(Players.opposite() , new TreeSet<>(new PawnComparator()));         
	 }
	
	public synchronized static ControllerImp getLog(){
		if(CONTROLLER==null){
			CONTROLLER = new ControllerImp();
		}
		return CONTROLLER;
	}


	
	
	

}
