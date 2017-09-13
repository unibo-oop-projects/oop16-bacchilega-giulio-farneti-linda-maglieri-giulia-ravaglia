package utilities;

/**
 * 
 */
public enum Players {

    /**
     * 
     */
    playerWhite, playerBlack;

    /**
     * Return the opposite player of p.
     * @param p the given player
     * @return Player
     */
    public static Players opposite(final Players p) {
        if (p.equals(playerBlack)) {
            return playerWhite;
        }
        return playerBlack;
    }
}
