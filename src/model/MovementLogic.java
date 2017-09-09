package model;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import utilities.Directions;
import utilities.Pair;

public interface MovementLogic {

    /*
     * return the possible movements obtained by all directions contained in dir, from the actual position, of a given distance
     */
    public Set<Pair<Integer,Integer>> getMoves(List<Directions> dir, Pair<Integer,Integer> actual, Optional<Integer> distance);
    
    /*
     * return a single path of movement, specifying the direction, the actual position and the distance
     */
    public Set<Pair<Integer,Integer>> getPath (Directions singleD, Optional<Integer> distance, Pair<Integer,Integer> actual);
    
    /*
     * return true if the given pair is included in the chessboard. The last position considered is the coordinate that contains
     * enemy pawn, to allow eating
     */
    public boolean isAccessible(final Pair<Integer,Integer> pair);
}
