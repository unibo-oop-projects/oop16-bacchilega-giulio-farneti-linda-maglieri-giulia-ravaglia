package controller.setting;

import java.util.Set;

import utilities.Pair;
import view.Chess;

public abstract class PossibleMoves {

	protected static final Chess VIEW = Chess.getLog();
	
	public abstract void checkPossibleMoves(Set<Pair<Integer,Integer>> possibleMoves);
}
