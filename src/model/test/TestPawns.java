package model.test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;

import org.junit.Test;

import model.utilities.pawns.King;
import model.utilities.pawns.Pawn;
import model.utilities.pawns.PawnTypes;
import model.utilities.pawns.Queen;
import model.utilities.pawns.SimplePawn;
import utilities.Pair;
import utilities.Players;

/**
 * 
 * @author : Giulio Bacchilega
 *
 */
public class TestPawns {

    /**
     * 
     */
    @Test
    public void testMovement() {
        Pawn king = new King(PawnTypes.King, Players.playerBlack, new Pair<Integer, Integer>(0, 0));
        assertTrue(king.getPossibleMoves().containsAll(Arrays.asList(new Pair<Integer, Integer>(1, 0), 
                                                            new Pair<Integer, Integer>(1, 1),
                                                            new Pair<Integer, Integer>(0, 1))));
        king.setNewPosition(new Pair<Integer, Integer>(1, 1));
        assertTrue(king.isMoved());

        king.resetMove();
        assertFalse(king.isMoved());

        Pawn sp = new SimplePawn(PawnTypes.SimplePawn, Players.playerWhite, new Pair<Integer, Integer>(0, 1));
        sp.setAfterCreation();
        assertTrue(sp.getPossibleMoves().containsAll(Arrays.asList(new Pair<Integer, Integer>(0, 2), 
                                                                   new Pair<Integer, Integer>(0, 3))));
    }

}
