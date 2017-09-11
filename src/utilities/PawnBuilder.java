package utilities;

import java.lang.reflect.Constructor;
import java.util.Optional;

public class PawnBuilder {

    public Pawn build(final PawnTypes name, final Players player, final Pair<Integer, Integer> actualPosition){
        Optional<Pawn> pawn = Optional.empty();
        try {
            Constructor<?> c = Class.forName("utilities."+name.toString()).getConstructor(PawnTypes.class, Players.class, Pair.class);
            pawn = Optional.of((Pawn)c.newInstance(name,player,actualPosition));
        } catch (Exception e) {
            e.printStackTrace();
        } 
        
        if (pawn.isPresent()){
            pawn.get().setAfterCreation();
        }
        return pawn.get();
    }
}
