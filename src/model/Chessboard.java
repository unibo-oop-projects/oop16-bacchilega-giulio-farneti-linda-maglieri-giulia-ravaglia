package model;

public class Chessboard {
    private final static Chessboard chessboard = new Chessboard();
    private final static int LIMIT = 7;
    
    private Chessboard(){
        
    }
    
    public void first(){
        System.out.println("Ciao");
    }
    
    public static Chessboard getLog(){
        return chessboard;
    }
}
