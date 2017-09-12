package utilities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import model.Movement;

public class Knight extends Pawn{

 List<Directions> directions = new ArrayList<>(Arrays.asList(Directions.knight_moves));
    
    public Knight(PawnTypes type, Players p, Pair<Integer,Integer> actualPosition){
        super(type,p,actualPosition);
    }

    @Override
    public Set<Pair<Integer, Integer>> getPossibleMoves() {
        return Movement.getLog().getMoves(directions, Optional.empty(), this.getActualPosition());
    }

    @Override
    public void setAfterCreation() {}

}
