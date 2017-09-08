package model;

import java.util.List;
import java.util.Map;
import java.util.Set;

import utilities.Pair;
import utilities.Pawn;
import utilities.Players;

public interface ChessboardModel {
    
    /*
     * return the map that associate each players with their set of pawns
     */
    public Map<Players,List<Pawn>> getSetOfPlayers();
    
    /*
     * return the pawn that is contained in given pair
     */
    public Pawn getPawnByCoordinate(final Pair<Integer,Integer> pair);
    
    /*
     * return true if the given pair contains a pawn, false otherwise
     */
    public boolean isEmpty(final Pair<Integer,Integer> pair);

    /*
     * return true if the given pair is included in the chessboard edge, false otherwise
     */
    public boolean isIncluded(final Pair<Integer,Integer> pair);
    
    /*
     * return a set that contains all the positions that are threatened by all pawns of player p
     */
    public Set<Pair<Integer,Integer>> threatenedCoordinates(Players p);
    
    /*
     * return a set that contains all the pawns that are contained in the given collection
     */
    public Set<Pair<Integer,Integer>> threatenedPawnsInCoordinates(final Set<Pair<Integer,Integer>> set);
    
    /*
     * return the coordinate that contains the king of player p
     */
    public Pair<Integer,Integer> getPlayerKingPosition(Players p);
    
    /*
     * return a set that contains the positions of all pawns in the chessboard
     */
    public Set<Pair<Integer,Integer>> getPlayersCoordinates();
    
    /*
     * moves the given pawn on the new given position
     */
    public void setMove(Pawn pawn, Pair<Integer,Integer> next);
    
    /*
     * puts the given pawn in the given coordinate, under the control of player p
     */
    public void putPawn(Pawn pawn, Pair<Integer,Integer> position, Players p);

    /*
     * removes the given pawn from the game
     */
    public void removePawn(final Pair<Integer,Integer> pair, Players p);
}
