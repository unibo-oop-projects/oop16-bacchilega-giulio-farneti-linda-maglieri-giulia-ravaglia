package utilities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StartingCoordinate {

private StartingCoordinate() {
        
    }
    private final static Map<PawnTypes, List<Pair<Integer,Integer>>> map = new HashMap<PawnTypes, List<Pair<Integer,Integer>>>(){
        private static final long serialVersionUID = 1L;
        {
            put(PawnTypes.SimplePawn, new ArrayList<>(Arrays.asList(new Pair<>(0,1),new Pair<>(1,1), new Pair<>(2,1), new Pair<>(3,1),
                                                                   new Pair<>(4,1),new Pair<>(5,1), new Pair<>(6,1), new Pair<>(7,1))));
            put(PawnTypes.Bishop, new ArrayList<>(Arrays.asList(new Pair<>(2,0),new Pair<>(5,0))));
            put(PawnTypes.Knight, new ArrayList<>(Arrays.asList(new Pair<>(1,0),new Pair<>(6,0))));
            put(PawnTypes.Rook, new ArrayList<>(Arrays.asList(new Pair<>(0,0),new Pair<>(7,0))));
            put(PawnTypes.King, new ArrayList<>(Arrays.asList(new Pair<>(4,0))));
            put(PawnTypes.Queen, new ArrayList<>(Arrays.asList(new Pair<>(3,0))));
        }
    };
    
    public static Map<PawnTypes, List<Pair<Integer,Integer>>> getMap(){
        return map;
    }
    
    public static List<Pair<Integer,Integer>> get(PawnTypes type){
        return map.get(type);
    }
}
