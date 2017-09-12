package utilities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import model.Movement;

public class Rook extends Pawn{

    List<Directions> directions = new ArrayList<>(Arrays.asList(Directions.VERTICAL, Directions.HORIZONTAL));
    public Rook(PawnTypes type, Players p, Pair<Integer,Integer> actualPosition){
        super(type,p,actualPosition);
    }

    @Override
    public Set<Pair<Integer, Integer>> getPossibleMoves() {
        Set<Pair<Integer,Integer>> moves = new HashSet<>();
        moves.addAll(Movement.getLog().getMoves(directions, Optional.empty(), this.getActualPosition()));
        return moves;
    }

    @Override
    public void setAfterCreation() {
        // TODO Auto-generated method stub
        
    }
}
