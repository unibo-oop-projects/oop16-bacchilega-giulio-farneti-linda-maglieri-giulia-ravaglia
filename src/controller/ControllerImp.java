package controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import model.Chessboard;
import model.Movement;
import utilities.Pair;
import utilities.Pawn;
import utilities.Players;

public class ControllerImp implements Controller{
	
	private static final ControllerImp CONTROLLER = new ControllerImp();
	//private Players p;	//the current player
	
			
	private ControllerImp(){}
	
	/**
	 * set the current Player
	 * @param p the Player turn
	 */
	@Override
	public void setPlayer(Players p){
		this.p=p;
	}
	
	/**
	 * @return the current Player
	 */
	@Override
	public Players getPlayer(){	
		return p;
	}
	
	/**
	 * change the current Player with the opposite Player
	 * 
	 */
	public void changeTurn(){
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
	
	public boolean canMove(Pair<Integer,Integer> startPosition , Pair<Integer,Integer> endPosition){
		Set<Pair> possibleMoves = new HashSet<>(GameLogic.getLog().getPossibleMove(w.getActualPosition()));
		return (possibleMoves.contains(endPosition));
		
	}
	
	public Set<Pair<Integer,Integer>> p{
		return threatenedPawnsInCoordinates();
	}
	
	/*
	public void move(){
		if(!canMove)
	}*/
	
	public static ControllerImp getLog(){
		return CONTROLLER;
	}
	
	

}
