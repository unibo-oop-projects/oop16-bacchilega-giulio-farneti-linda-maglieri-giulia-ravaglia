package controller;

import java.util.Set;

import utilities.Pair;
import view.Chess;

public abstract class ThreatPawns {

	protected static final Chess VIEW = Chess.getLog();
	
	abstract void viewThreatPawn(Set<Pair<Integer, Integer>> threatPawns);
}
