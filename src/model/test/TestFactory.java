package model.test;

import static org.junit.Assert.*;

import org.junit.Test;

import model.utilities.pawns.Pawn;
import model.utilities.pawns.PawnFactory;
import model.utilities.pawns.PawnTypes;
import utilities.Pair;
import utilities.Players;

/**
 * 
 * @author : Giulio Bacchilega
 *
 */
public class TestFactory {

    @Test
    public void test() {
        PawnFactory factory = new PawnFactory();
        Pawn pawn = factory.build(PawnTypes.Queen, Players.playerWhite, new Pair<Integer, Integer> (4, 4));
        assertTrue(pawn.compare(Players.playerWhite));
        assertTrue(pawn.compare(PawnTypes.Queen));
        assertTrue(pawn.compare(new Pair<Integer, Integer> (4, 4)));
    }

}
