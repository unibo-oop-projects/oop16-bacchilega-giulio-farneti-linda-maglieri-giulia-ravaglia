package controller.setting;

import java.util.Set;

import utilities.Pair;

public class ThreatActive extends ThreatPawns{


	public void viewThreatPawn(Set<Pair<Integer, Integer>> threatPawns) {
		VIEW.showThreatenedPawns(threatPawns);
	}

}
