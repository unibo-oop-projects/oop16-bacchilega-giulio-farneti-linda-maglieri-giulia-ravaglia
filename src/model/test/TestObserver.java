package model.test;



import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import model.Chessboard;
import model.GameLogic;
import model.KingObserver;
import model.utilities.pawns.King;
import utilities.Pair;
import utilities.Players;

/**
 * 
 * @author : Giulio Bacchilega.
 *
 */
public class TestObserver {

    /**
     * Test KingObserver class.
     */
    @Test
    public void test() {
        GameLogic.getLog().setKingObservers();
        final King king = (King) Chessboard.getLog().getKingByPlayer(Players.playerWhite);

        assertFalse(GameLogic.getLog().isOppositePlayerUnderCheck());
        GameLogic.getLog().setNextMove(king, new Pair<>(5, 5));
        GameLogic.getLog().changePlayer();
        GameLogic.getLog().setNextMove(Chessboard.getLog().getPawnByCoordinate(new Pair<>(3, 7)), new Pair<>(4, 4));
        assertTrue(GameLogic.getLog().isOppositePlayerUnderCheck());

    }

}
