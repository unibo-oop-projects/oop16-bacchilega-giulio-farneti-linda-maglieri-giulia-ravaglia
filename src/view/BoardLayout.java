package view;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import utilities.Players;
import utilitiesView.ScreenDimension.ScreenDim;

public class BoardLayout extends Application {
	Stage stage;
	Scene scene;
	/* principal panel*/
	BorderPane b = new BorderPane();
	private static BoardLayout board;
	private static Chess C = Chess.getLog(); 
	Label turn = new Label();
	Players actualPlayer;
	private String color = "brown";
	
	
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
		//String s = OptionsMenu.getLog().boardChoice();
		//System.out.println(s);
		b.setTop(turn);
		turn.setAlignment(Pos.TOP_LEFT);
		b.setLeft(PawnsRemoved.getLog().getPane());
		scene = new Scene(b, ScreenDim.getWidth(), ScreenDim.getHeight());
		if (this.color == null){
			this.color = "brown";
		}
		String path = this.color.concat("Board.css");
		System.out.println("COLOR: "+path);
		scene.getStylesheets().addAll(BoardLayout.class.getResource(path).toExternalForm());
		stage.setScene(scene);
<<<<<<< HEAD
		//stage.setResizable(false);
=======
		stage.setResizable(false);
		stage.initStyle(StageStyle.UNDECORATED);
>>>>>>> master
		stage.show();
		
	}
	
		public void refresh(Players actualPlayer){
		if(actualPlayer.equals(Players.playerWhite)) {
		turn.setText("Player White:");	
		} else {
		turn.setText("Player Black:");	
		}
		
	}
		public void setColor (String s){
			System.out.println("COLOR : " + s);
			this.color = s;
		}
		
	
	
	public static BoardLayout getLog(){
		if(board == null){
			 board = new BoardLayout();
		}
		return board;
	}
	
	//public static void main(String[] args) {launch(args);}

	
}
