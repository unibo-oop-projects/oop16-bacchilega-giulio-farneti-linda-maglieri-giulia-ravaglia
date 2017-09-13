package model;

import java.util.List;
import java.util.Map;
import java.util.Set;

import utilities.Pair;
import utilities.Pawn;
import utilities.Players;

/**
 * 
 */
public interface ChessboardModel {

    /**
     * @return the map that associate each players with their set of pawns
     */
    Map<Players, List<Pawn>> getSetOfPlayers();

    /**
     * @param pair
     * @return the pawn that is contained in given pair
     */
    Pawn getPawnByCoordinate(final Pair<Integer, Integer> pair);

    /**
     * @return true if the given pair contains a pawn, false otherwise
     */
    boolean isEmpty(final Pair<Integer, Integer> pair);

    /**
     * @param pair
     * @return true if the given pair is included in the chessboard edge, false otherwise
     */
    boolean isIncluded(final Pair<Integer, Integer> pair);

    /**
     * @return a set that contains all the positions that are threatened by all pawns of player p
     * @param p
     */
    Set<Pair<Integer, Integer>> threatenedCoordinates(Players p);

    /*
     * return a set that contains all the pawns that are contained in the given collection
     */
    Set<Pair<Integer,Integer>> threatenedPawnsInCoordinates(final Set<Pair<Integer, Integer>> set);

    /*
     * return the coordinate that contains the king of player p
     */
    Pair<Integer, Integer> getPlayerKingPosition(Players p);

    /*
     * return a set that contains the positions of all pawns in the chessboard
     */
    Set<Pair<Integer, Integer>> getPlayersCoordinates();

    /*
     * moves the given pawn on the new given position
     */
    void setMove(Pawn pawn, Pair<Integer, Integer> next);

    /*
     * puts the given pawn in the given coordinate, under the control of player p
     */
    void putPawn(Pawn pawn, Pair<Integer, Integer> position, Players p);

    /*
     * removes the given pawn from the game
     */
     void removePawn(final Pair<Integer, Integer> pair, Players p);
}
