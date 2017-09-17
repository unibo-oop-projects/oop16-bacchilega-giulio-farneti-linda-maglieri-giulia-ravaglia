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
	private Set<Pair<Integer,Integer>> possibleMoves;
	private Pawn selectedPawn ;
	private Scacchiera view;
			
	private ControllerImp(){
		
		view = new Scacchiera();
	}
	
	
	public void changeTurn(){/*vedere bene dove metterla!!!!*/
		GL.changePlayer();
		notifyViewTurn();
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

	public void getPawn(Pair<Integer,Integer> coordinate){
		this.selectedPawn=CH.getPawnByCoordinate(coordinate);
	}
	
	/*devo fare un metodo per controllare che le coordinate che ricevo abbiano al loro interno una pedina Metodo chessboard.isempty*/
	/*e fare un controlle su un giocatore se la pedina è la sua*/
	
	private boolean canMove(Pair<Integer,Integer> startPosition , Pair<Integer,Integer> endPosition){
		//Pawn w = getPawn(startPosition);	
		return (possibleMoves.contains(endPosition));	
	}
	
	
	/*
	public Set<Pair<Integer,Integer>> getThreatenedPawns(){
		return Chessboard.getLog().threatenedPawnsInCoordinates();
	}
	*/
	
	public void onChessboardtHit(Pair<Integer,Integer> hit){
		if(isSelectedPawn()){
			move(hit);
		}else{ /*nessun pezzo era selezionato*/
			if(!CH.isEmpty(hit)){	 /*la casella contiene un pezzo*/
				if (CH.getPawnByCoordinate(hit).getPlayer().equals(GL.getActualPlayer()) ){  /*il pezzo è del giocatore attuale*/
					selectedPawn = CH.getPawnByCoordinate(hit);
					getPossibleMoves(hit);
					view.showAllowedMoves(CH.threatenedPawnsInCoordinates());
				}
			}else{
				selectedPawn=null;
			}	
		}
	}
	
	private void move(Pair<Integer,Integer> endPosition){
		if(canMove(selectedPawn.getActualPosition(),endPosition)){
			if(!CH.isEmpty(endPosition)){
				CH.removePawn(endPosition, Players.opposite());
			}
			GL.setNextMove(selectedPawn, endPosition);
			view.setPawnsIntoChessBoard(CH.getMapOfPlayers());
		}
	}
	
	private void getPossibleMoves(Pair<Integer,Integer> position){
		possibleMoves =  new HashSet<>(GL.getPossibleMoves(position));
	}
	
	private boolean isSelectedPawn(){
		return selectedPawn!=null;
	}
	/*
	public void move(){
		if(!canMove)
	}*/
	
	
	public static ControllerImp getLog(){
		return CONTROLLER;
	}


	
	
	

}
