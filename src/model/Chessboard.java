package model;

import java.util.ArrayList;


import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import utilities.Pair;
import utilities.Pawn;
import utilities.PawnBuilder;
import utilities.PawnTypes;
import utilities.Players;
import utilities.SimplePawn;
import utilities.StartingCoordinate;

/**
 * 
 */
public final class Chessboard implements ChessboardModel {
    private static final Chessboard CHESSBOARD = new Chessboard();
    private static final int LIMIT = 7;
    private final PawnBuilder pb = new PawnBuilder();
    private Map<Players, List<Pawn>> playersMap = new HashMap<>();
    private Map<Pair<Integer, Integer>, Pawn> pawnsMap = new HashMap<>();

    private Chessboard() {
        this.buildPawnsCoordinateMap();
        this.buildPawnsMap();
    }

    private void buildPawnsCoordinateMap() {
        Map<PawnTypes, List<Pair<Integer, Integer>>> pawnsWhiteMap = new HashMap<>();
        StartingCoordinate.getMap().keySet().forEach(x-> pawnsWhiteMap.put(x, StartingCoordinate.get(x)));
        this.setPlayersMap(pawnsWhiteMap);
    }

    private void setPlayersMap(final Map<PawnTypes, List<Pair<Integer, Integer>>> pawnsWhiteMap) {
        List<Pawn> player1 = new ArrayList<>();
        List<Pawn> player2 = new ArrayList<>();
        for (PawnTypes p : pawnsWhiteMap.keySet()) {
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

    private List<Pawn> getSpecular(final List<Pawn> list) {
        List<Pawn> specular = new ArrayList<>();
        for (Pawn p : list) {
            Pair<Integer, Integer> specularPosition = new Pair<>(p.getActualPosition().getX(), LIMIT - p.getActualPosition().getY());
            Pawn pawn = this.pb.build(p.getType(), Players.playerBlack, specularPosition);
            specular.add(pawn);
        }
        return specular;
    }

    private void buildPawnsMap() {
        this.playersMap.values().forEach(x-> x.stream().forEach(y-> this.pawnsMap.put(y.getActualPosition(), y)));
    }

    @Override
    public Map<Players, List<Pawn>> getSetOfPlayers() {
        return this.playersMap;
    }

    @Override
    public Pawn getPawnByCoordinate(final Pair<Integer, Integer> pair) {
        return this.pawnsMap.get(pair);
    }

    @Override
    public boolean isEmpty(final Pair<Integer, Integer> pair) {
        return !this.pawnsMap.containsKey(pair);
    }

    @Override
    public boolean isIncluded(final Pair<Integer, Integer> pair) {
        return (pair.getX() <= LIMIT && pair.getX() >= 0 && pair.getY() >= 0 && pair.getY() <= LIMIT);
    }

    @Override
    public Set<Pair<Integer, Integer>> threatenedCoordinates(final Players p) {
        Set<Pair<Integer, Integer>> set =  new HashSet<>();
        for (Pawn pawn : this.playersMap.get(p)) {
            if (pawn.compare(PawnTypes.SimplePawn)) {
                SimplePawn t = (SimplePawn) pawn;
                set.addAll(t.getDirectionsToEat());
            } else {
                set.addAll(pawn.getPossibleMoves());
            }
        }
        return set;
    }

    @Override
    public Set<Pair<Integer, Integer>> threatenedPawnsInCoordinates(final Set<Pair<Integer, Integer>> set) {
        /*return set.stream()
                .filter(x-> !this.isEmpty(x))
                .filter(y-> this.getPawnByCoordinate(y).compare(GameLogic.getLog().getActualPlayer()))
                .collect(Collectors.toSet());*/
        return new HashSet<>();
    }

    @Override
    public Pawn getPlayerKingPosition(final Players p) {
        return this.playersMap.get(p).stream()
                .filter(x-> x.compare(PawnTypes.King))
                .findFirst().get();
    }

    @Override
    public Set<Pair<Integer, Integer>> getPlayersCoordinates() {
        return this.pawnsMap.keySet();
    }

    @Override
    public void setMove(final Pawn pawn, final Pair<Integer, Integer> next) {
        this.pawnsMap.remove(pawn.getActualPosition());
        this.pawnsMap.put(next, pawn);
        pawn.setNewPosition(next);
    }

    @Override
    public void putPawn(final Pawn pawn, final Pair<Integer, Integer> position, final Players p) {
        this.pawnsMap.put(position, pawn);
        this.playersMap.get(p).add(pawn);
    }

    @Override
    public void removePawn(final Pair<Integer, Integer> pair, final Players p) {
        this.playersMap.get(p).remove(this.getPawnByCoordinate(pair));
        this.pawnsMap.remove(pair);
    }

    /**
    @return the singleton of this class 
    */
    public static Chessboard getLog() {
        return CHESSBOARD;
    }
}
