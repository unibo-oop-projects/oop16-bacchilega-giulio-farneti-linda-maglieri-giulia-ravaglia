package controller;

import java.util.Set;
import utilities.Pair;
import view.Chess;

public class MovesActive extends PossibleMoves{

	void checkPossibleMoves(Set<Pair<Integer,Integer>> possibleMoves) {
		VIEW.showAllowedMoves(possibleMoves); 
	}

}
