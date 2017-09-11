package utilities;

import java.util.Set;

public interface PawnInterface {

    public void setNewPosition(final Pair<Integer,Integer> next);
    
    public PawnTypes getType();
    
    public Players getPlayer();
    
    public Pair<Integer, Integer> getActualPosition();
    
    public void resetMove();
    
    public void setMoved();
    
    public boolean isMoved();
    
    public abstract Set<Pair<Integer, Integer>> getPossibleMoves();
    
    public abstract void setAfterCreation();
    
    public String toString();
}
