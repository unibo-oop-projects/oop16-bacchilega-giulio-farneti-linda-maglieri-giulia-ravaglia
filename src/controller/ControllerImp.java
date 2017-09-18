package controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import model.Chessboard;
import model.GameLogic;
import model.Movement;
import utilities.Pair;
import utilities.Pawn;
import utilities.Players;
import view.Scacchiera;

public class ControllerImp implements Controller{
	
	private static final ControllerImp CONTROLLER = new ControllerImp();
	private static final GameLogic GL = GameLogic.getLog();
	private static final Chessboard CH = Chessboard.getLog();
	private static final Scacchiera VIEW = Scacchiera.getLog();
	private Set<Pair<Integer,Integer>> possibleMoves;
	private Map<Players,List<Pawn>> eatenPawn = new HashMap<>();
	private Pawn selectedPawn ;
	
			
	private ControllerImp(){
		GL.setKingObservers();
	}
	
	
	private void notifyViewTurn(){
		
	}
	
	public  List<Pawn> getPawnList(){	
		Map<Players,List<Pawn>> mapOfPlayer = new HashMap<>(Chessboard.getLog().getMapOfPlayers());
		List<Pawn> pawnList = new ArrayList<>();
		
		for(Players p: mapOfPlayer.keySet()){
			pawnList.addAll(mapOfPlayer.get(p));
		}
		return pawnList;
	}

	
	
	public Set<Pair<Integer,Integer>> getThreatenedPawns(){
		return CH.threatenedPawnsInCoordinates();
	}
	
	
	public void onChessboardHit(Pair<Integer,Integer> hit){
		if(isSelectedPawn()){
			move(hit);
		}else{ /*nessun pezzo era selezionato*/
			if(!CH.isEmpty(hit)){	 /*la casella contiene un pezzo*/
				if (CH.getPawnByCoordinate(hit).getPlayer().equals(GL.getActualPlayer()) ){  /*il pezzo è del giocatore attuale*/
					getPawn(hit);
					getPossibleMoves(hit);
					SC.showAllowedMoves(this.possibleMoves); /*fa mostrare alla view le mosse possibili*/
				}
			}else{
				selectedPawn=null;
				this.possibleMoves=null;
			}	
		}
	}
	
	private void move(Pair<Integer,Integer> endPosition){ //muove il pezzo se può muovere
		if(canMove(selectedPawn.getActualPosition(),endPosition)){
			if(!CH.isEmpty(endPosition)){ /*mangia una pedina*/
				eatPawn(endPosition);	
			}
			GL.setNextMove(selectedPawn, endPosition);//muove la pedina nel model
			VIEW.setNextMove(selectedPawn, endPosition);// fa muovere la pedina nella view
			
			/*if(GL.isCheckMate()){
				
			}*/
			changeTurn();
		}
	}
		
	private void eatPawn(Pair<Integer,Integer> endPosition){
		Pawn eaten = CH.getPawnByCoordinate(endPosition);
		
		if(eatenPawn.get(Players.opposite())==null) eatenPawn.put(Players.opposite(),new ArrayList<Pawn>()); /*se la lista è vuota creo una lista*/
		List l = eatenPawn.get(Players.opposite());
		l.add(eaten);
		eatenPawn.put(Players.opposite(),l);
		
		CH.removePawn(endPosition, Players.opposite());//notifico il model
		VIEW.removePawn(endPosition);//notifico la view
		
		if(/*è SCACCO MATTO?*/){
			VIEW.setNextMove(selectedPawn, endPosition);// fa muovere la pedina nella view
			VIEW./*scacco matto*/();
		}
		
	}
	
	private void getPawn(Pair<Integer,Integer> coordinate){
		this.selectedPawn=CH.getPawnByCoordinate(coordinate);
	}
	
	private void changeTurn(){/*vedere bene dove metterla!!!!*/
		GL.changePlayer();
		notifyViewTurn();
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
	
	
	
	public static ControllerImp getLog(){
		return CONTROLLER;
	}


	
	
	

}
