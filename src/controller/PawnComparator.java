package controller;

import java.util.Comparator;

import model.utilities.pawns.Pawn;

public class PawnComparator implements Comparator<Pawn> {

	public int compare(Pawn pw1, Pawn pw2) {	
		return (((Pawn) pw1).getType().compareTo(((Pawn) pw2).getType()));
	}

	

	
}
