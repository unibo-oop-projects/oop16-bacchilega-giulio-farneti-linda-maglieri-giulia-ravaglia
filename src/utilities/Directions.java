package utilities;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public enum Directions {

    SOUTH, NORTH, EAST, WEST, SE, SW, NE, NW, knight_moves, VERTICAL, HORIZONTAL, DIAGONAL_1, DIAGONAL_2;
    
    private final static Map<Directions, List<Directions>> map = new HashMap<Directions, List<Directions>>(){
        private static final long serialVersionUID = 1L;
        {
            put (VERTICAL, Arrays.asList(NORTH,SOUTH));
            put (HORIZONTAL, Arrays.asList(WEST,EAST));
            put (DIAGONAL_1, Arrays.asList(NE,SW));
            put (DIAGONAL_2, Arrays.asList(NW,SE));
        }
    };
    
    public static List<Directions> get(final Directions dir){
        if (!map.containsKey(dir)){
            return Arrays.asList(dir);
        }
        return map.get(dir);
    }
    
    public static Directions getLineBySingleDirections(Directions d){
        return map.keySet().stream().filter(x-> map.get(x).contains(d)).findFirst().get();
    }
    
    public static Directions getOpposite(Directions dir){
        Optional<Directions> row = Optional.empty();
        row = map.keySet().stream().filter(x-> map.get(x).contains(dir)).findFirst();
        return map.get(row.get()).stream().filter(x-> !x.equals(dir)).findFirst().get();
    }
}
