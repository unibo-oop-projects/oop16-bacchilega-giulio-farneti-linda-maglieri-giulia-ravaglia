package view;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import utilities.Players;
import utilitiesView.ScreenDimension.ScreenDim;

public class BoardLayout extends Application {
	Stage stage;
	Scene scene;
	/* principal panel*/
	BorderPane b = new BorderPane();
	private static Chess C = Chess.getLog(); 
	Label turn = new Label();
	private static BoardLayout board ;
	Players actualPlayer;
	
	
	SideMenu verticalBox;
	
	@Override
	public void start(Stage arg0) /*throws Exception*/ {
		this.stage = arg0;
		stage.setTitle("CHESSBOARD");
		verticalBox = new SideMenu();
		
		b.setRight(verticalBox.display("sideMenu")) ;
		try {
			b.setTop(TopBox.display("top"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			b.setCenter(C.display("ciao"));
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
		//String s = actualPlayer == Players.playerWhite ? "Player White:"  : "Player Black:" ;
		//turn.setText(s);
		b.setTop(turn);
		turn.setAlignment(Pos.TOP_LEFT);
		//b.setLeft(PawnsRemoved.getLog().getPane());
		scene = new Scene(b, ScreenDim.getWidth(), ScreenDim.getHeight());
		scene.getStylesheets().addAll(BoardLayout.class.getResource(OptionsMenu.getLog().boardChoice()+"Board.css").toExternalForm());
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
		
	}
	
		public void refresh(Players actualPlayer){
		if(actualPlayer.equals(Players.playerWhite)) {
		turn.setText("Player White:");	
		} else {
		turn.setText("Player Black:");	
		}
		
	}
	
	
	public static BoardLayout getLog(){
		if(board == null){
			 board = new BoardLayout();
		}
		return board;
	}
	
	//public static void main(String[] args) {launch(args);}

	
}
