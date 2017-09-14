package utilities;

import java.lang.reflect.Method;
import java.util.Set;

/**
 * 
 */

public abstract class Pawn implements PawnInterface {
    private final PawnTypes name;
    private final Players player;
   // private ImageIcon icon;
    private Pair<Integer, Integer> actualPosition;
   // private final static String PATH = "/home/giulio/Scrivania/Immagini/pedine_2/";
    private boolean moved;

    /**
     * Contructor of this class.
     * @param type the type of this pawn
     * @param p the player owner of this pawn
     * @param actualPosition the current position of this pawn
     */
    public Pawn(final PawnTypes type, final Players p, final Pair<Integer, Integer> actualPosition) {
        this.name = type;
        this.player = p;
        this.actualPosition = actualPosition;
        this.moved = false;
    }

    /*public void setImage(){
        if (this.player.equals(Players.playerWhite)){
            this.icon = getImage("w_"+this.getType(),60,60);
        }else{
            this.icon = getImage("b_"+this.getType(),60,60);
        }
    }*/

    public void setNewPosition(final Pair<Integer, Integer> next) {
        this.actualPosition = next;
    }

    public PawnTypes getType(){
        return this.name;
    }

    /*public ImageIcon getImage(){
        return this.icon;
    }*/

    public Players getPlayer() {
        return this.player;
    }

    public Pair<Integer, Integer> getActualPosition() {
        return this.actualPosition;
    }

    public void resetMove() {
        this.moved = false;
    }

    public void setMoved() {
        this.moved = true;
    }

    public boolean isMoved() {
        return this.moved;
    }

    public abstract Set<Pair<Integer, Integer>> getPossibleMoves();

    public abstract void setAfterCreation();

    /*public static ImageIcon getImage(final String imageName, final int width, final int height){
        ImageIcon ic = new ImageIcon(PATH+""+imageName+".png");
        Image im = ic.getImage().getScaledInstance(width,height, Image.SCALE_DEFAULT);
        ic.setImage(im);
        return ic;
    }*/

    public String toString() {
        return "(" + this.getType() + "->" + this.getActualPosition() + ")";
    }

    public <X> boolean compare(final X toCompare) {
        for (Method m : Pawn.class.getDeclaredMethods()) {
            if (m.getReturnType().equals(toCompare.getClass())) {
                try {
                    return m.invoke(this).equals(toCompare);
                } catch (Exception e) { }
            }
        }
        return false;
    }
}
