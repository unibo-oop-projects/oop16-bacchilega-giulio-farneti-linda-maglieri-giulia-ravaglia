package utilities;

public enum Players {

    playerWhite, playerBlack;
    
    public static Players opposite(Players p){
        if (p.equals(playerBlack)){
            return playerWhite;
        }
        return playerBlack;
    }
}
