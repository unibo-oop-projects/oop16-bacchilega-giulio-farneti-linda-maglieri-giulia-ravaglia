package model;

import java.util.List;
import java.util.Map;
import java.util.Set;

import utilities.Pair;
import utilities.Pawn;
import utilities.Players;

public final class Chessboard implements ChessboardModel {
    private final static Chessboard chessboard = new Chessboard();
    private final static int LIMIT = 7;
        
    private Chessboard(){
            
    }
        
    public static Chessboard getLog() {
        return chessboard;
    }

    @Override
    public Map<Players, List<Pawn>> getSetOfPlayers() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Pawn getPawnByCoordinate(Pair<Integer, Integer> pair) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean isEmpty(Pair<Integer, Integer> pair) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean isIncluded(Pair<Integer, Integer> pair) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public Set<Pair<Integer, Integer>> threatenedCoordinates(Players p) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Set<Pair<Integer, Integer>> threatenedPawnsInCoordinates(Set<Pair<Integer, Integer>> set) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Pair<Integer, Integer> getPlayerKingPosition(Players p) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Set<Pair<Integer, Integer>> getPlayersCoordinates() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void setMove(Pawn pawn, Pair<Integer, Integer> next) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void putPawn(Pawn pawn, Pair<Integer, Integer> position, Players p) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void removePawn(Pair<Integer, Integer> pair, Players p) {
        // TODO Auto-generated method stub
        
    }
}
