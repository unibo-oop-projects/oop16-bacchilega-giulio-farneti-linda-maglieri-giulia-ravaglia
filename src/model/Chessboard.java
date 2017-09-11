package model;

import java.util.ArrayList;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import utilities.Pair;
import utilities.Pawn;
import utilities.PawnBuilder;
import utilities.PawnTypes;
import utilities.Players;
import utilities.StartingCoordinate;

public final class Chessboard implements ChessboardModel {
    private final static Chessboard chessboard = new Chessboard();
    private final static int LIMIT = 7;
    private final PawnBuilder pb = new PawnBuilder();
    private Map<Players, List<Pawn>> playersMap = new HashMap<>();
    private Map<Pair<Integer,Integer>, Pawn> pawnsMap = new HashMap<>();
    
    private Chessboard(){
        this.buildPawnsCoordinateMap();
        this.buildPawnsMap();
    }
        
    private void buildPawnsCoordinateMap(){
        Map<PawnTypes, List<Pair<Integer,Integer>>> pawnsWhiteMap = new HashMap<>();
        StartingCoordinate.getMap().keySet().forEach(x-> pawnsWhiteMap.put(x, StartingCoordinate.get(x)));
        this.setPlayersMap(pawnsWhiteMap);
    }
    
    private void setPlayersMap( Map<PawnTypes, List<Pair<Integer,Integer>>> pawnsWhiteMap){
        List<Pawn> player1 = new ArrayList<>();
        List<Pawn> player2 = new ArrayList<>();
        for (PawnTypes p : pawnsWhiteMap.keySet()){
            pawnsWhiteMap.get(p).stream()
                                 .map(x-> pb.build(p, Players.playerWhite, x))
                                 .forEach(e-> player1.add(e));         
        }
        player2 = this.getSpecular(player1);
        this.playersMap.put(Players.playerWhite, player1);
        this.playersMap.put(Players.playerBlack, player2); 
        //player1.stream().forEach(x-> x.setImage());
       // player2.stream().forEach(x-> x.setImage());
    }
    
    private List<Pawn> getSpecular(List<Pawn> list){
        List<Pawn> specular = new ArrayList<>();
        for (Pawn p : list){
            Pair<Integer,Integer> specularPosition = new Pair<>(p.getActualPosition().getX(), LIMIT - p.getActualPosition().getY());
            Pawn pawn = this.pb.build(p.getType(), Players.playerBlack, specularPosition);
            specular.add(pawn);
        }
        return specular;
    }
    
    private void buildPawnsMap(){
        this.playersMap.values().forEach(x-> x.stream().forEach(y-> this.pawnsMap.put(y.getActualPosition(), y)));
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
