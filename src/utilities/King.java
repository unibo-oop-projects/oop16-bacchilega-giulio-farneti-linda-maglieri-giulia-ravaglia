package utilities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import model.Movement;

/**
 *
 */
public class King extends Pawn {

    private List<Directions> directions = new ArrayList<>(Arrays.asList(Directions.VERTICAL, Directions.HORIZONTAL, Directions.DIAGONAL_1, Directions.DIAGONAL_2));

    /**
     * @param type the type of this pawn
     * @param p the player owner of this pawn
     * @param actualPosition the starting position of this pawn
     */
    public King(final PawnTypes type, final Players p, final Pair<Integer, Integer> actualPosition) {
        super(type, p, actualPosition);
    }

    @Override
    public Set<Pair<Integer, Integer>> getPossibleMoves() {
        Set<Pair<Integer, Integer>> moves = new HashSet<>();
        moves.addAll(Movement.getLog().getMoves(directions, Optional.of(1), this.getActualPosition()));
        return moves;
    }

    @Override
    public void setAfterCreation() {
        // TODO Auto-generated method stub
    }

    @Override
    public <X> boolean toCompare(final X toCompare) {
        return super.compare(toCompare);
    }
}
