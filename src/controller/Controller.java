package controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import utilities.Pair;
import model.utilities.pawns.*;
import utilities.Players;

/**
 * Controller Interface.
 */

public interface Controller {
	
    /**
     * change the current Player with the opposite Player 
     */
    //void changeTurn();

    /**
     * @return the list of all Pawn in the Chessboard
     */
    //public  List<Pawn> getPawnList();

    /**
     * giving the starting position it return if the pawn can move in the ending position
     * @param startPosition: the position where the pawn is
     * @param endPosition: the position where the pawn want to go
     * @return true: the pawn can move in endPosition, false: it can't
     */
    //public boolean canMove(Pair<Integer,Integer> startPosition , Pair<Integer,Integer> endPosition);

    /**
     * @return all the threatened Pawns
     */
    //public Set<Pair<Integer,Integer>> getThreatenedPawns();

    /**
     * @param position: the position of a given pawn
     * @return a set of pair that are all the coordinate where the pawn in the
     * given position can go
     */
    //public Set<Pair<Integer,Integer>> possibleMoves(Pair<Integer,Integer> position);
    /**
     * active the mode whit the timer
     */
    public void timeCheck();
    /**
     * actives the possibility to see the possible moves for each Pawn selected
     */
    public void movesCheck();
    /**
     * active the possibility to see the threat moves
     */
    public void threatCheck();
    
    
    
    /**
     * @return seeThreatPawn
     */
    public boolean getThreat();

    /**
     * @return seePossibleMove
     */
    public boolean getMoves();
    /**
     * @return timeGame
     */
    public boolean getTime();

}
