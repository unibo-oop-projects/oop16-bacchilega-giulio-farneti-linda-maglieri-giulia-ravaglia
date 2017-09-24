package controller;

import java.util.Comparator;

import model.utilities.pawns.Pawn;
import utilities.Pair;

public class PawnComparator implements Comparator<Pair<Pawn,Integer>> {

	

    @Override
    public int compare(Pair<Pawn, Integer> pw1, Pair<Pawn, Integer> pw2) {    
        return pw1.getX().getType().compareTo(pw2.getX().getType());
    }

	

	
}
