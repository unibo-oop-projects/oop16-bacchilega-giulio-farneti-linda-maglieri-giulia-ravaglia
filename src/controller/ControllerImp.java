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

public class ControllerImp implements Controller{
	
	private static final ControllerImp CONTROLLER = new ControllerImp();
	private static final GameLogic GL = GameLogic.getLog();
	private static final Chessboard CH = Chessboard.getLog();
	//private Players p;	//the current player
	private Pawn pawn ;
			
	private ControllerImp(){}
	
	
	public void changeTurn(){/*vedere bene dove metterla!!!!*/
		GameLogic.getLog().changePlayer();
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
		this.pawn=CH.getPawnByCoordinate(coordinate);
	}
	
	/*devo fare un metodo per controllare che le coordinate che ricevo abbiano al loro interno una pedina Metodo chessboard.isempty*/
	/*e fare un controlle su un giocatore se la pedina è la sua*/
	
	public boolean canMove(Pair<Integer,Integer> startPosition , Pair<Integer,Integer> endPosition){
		Set<Pair> possibleMoves = new HashSet<>(GL.getPossibleMoves(startPosition));
		/*aggiornare il model se puo muovere*/
		//Pawn w = getPawn(startPosition);
		GL.setNextMove(pawn, endPosition);
		
		return (possibleMoves.contains(endPosition));	
	}
	
	public Set<Pair<Integer,Integer>> possibleMoves(Pair<Integer,Integer> position){
		return new HashSet<>(GL.getPossibleMoves(position));
	}
	
	public Set<Pair<Integer,Integer>> getThreatenedPawns(){
		return Chessboard.getLog().threatenedPawnsInCoordinates();
	}
	
	
	/*
	public void move(){
		if(!canMove)
	}*/
	
	
	public static ControllerImp getLog(){
		return CONTROLLER;
	}


	
	
	

}
