package controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import utilities.Pair;
import utilities.Pawn;
import utilities.Players;

/**
 * Controller Interface.
 */

public interface Controller {
	
	

	/**
	 * set the current Player
	 * @param p the Player turn
	 */
	void setPlayer(Players p);
	
	/**
	 * @return the current Player 
	 */
	Players getPlayer();
	
	/**
	 * change the current Player with the opposite Player 
	 */
	void changePlayer();
	
	/**
	 * @return the list of all Pawn in the Chessboard
	 */
	public  List<Pawn> getPawnList();
	
	/**
	 * giving the starting position it return if the pawn can move in the ending position
	 * @param startPosition: the position where the pawn is
	 * @param endPosition: the position where the pawn want to go
	 * @return true: the pawn can move in endPosition, false: it can't
	 */
	boolean canMove(Pair<Integer,Integer> startPosition , Pair<Integer,Integer> endPosition);
	
	
}
