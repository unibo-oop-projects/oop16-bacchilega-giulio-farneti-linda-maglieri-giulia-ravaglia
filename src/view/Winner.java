package view;

import utilities.Players;
/**
 * 
 * Author : Giulia Maglieri.
 *
 */
public final class Winner {
    /**
     * 
     */
     private Winner() { }
    /**
     * 
     * @return String
     */
    public static String winner() {
        if (Chess.getLog().getActualPlayer().equals(Players.playerWhite)) {
            return "Black";
        } else {
            return "White";
        }
    }

}
