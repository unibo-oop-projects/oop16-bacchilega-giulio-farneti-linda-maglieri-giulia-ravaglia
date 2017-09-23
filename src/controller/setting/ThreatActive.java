package controller.setting;

import java.util.Set;

import utilities.Pair;

public class ThreatActive extends ThreatPawns{


	public void viewThreatPawn(Set<Pair<Integer, Integer>> threatPawns){
		System.out.println("stampa");
		VIEW.showThreatenedPawns(threatPawns);
	}

}
