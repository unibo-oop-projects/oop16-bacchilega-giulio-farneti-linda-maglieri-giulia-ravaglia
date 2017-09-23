package controller.setting;

import java.util.Set;
import utilities.Pair;
import view.Chess;

public class MovesActive extends PossibleMoves{

	public void checkPossibleMoves(Set<Pair<Integer,Integer>> possibleMoves) {
		//System.out.println("CHIAMA ACTIVE");
		VIEW.showAllowedMoves(possibleMoves); 
	}

}
