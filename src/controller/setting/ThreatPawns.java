package controller.setting;

import java.util.Set;

import utilities.Pair;
import view.Chess;

public abstract class ThreatPawns {

	protected static final Chess VIEW = Chess.getLog();
	
	public abstract void viewThreatPawn(Set<Pair<Integer, Integer>> threatPawns);
}
