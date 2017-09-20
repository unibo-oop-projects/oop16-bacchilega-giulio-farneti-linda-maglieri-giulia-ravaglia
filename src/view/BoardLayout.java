package view;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import utilitiesView.ScreenDimension.ScreenDim;

public class BoardLayout extends Application {
	Stage stage;
	Scene scene;
	/* principal panel*/
	BorderPane b = new BorderPane();
	private static Chess C = Chess.getLog(); 
	Label turn = new Label();
	//private pawnsRemoved removedBox = new pawnsRemoved();
	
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
		turn.setAlignment(Pos.BOTTOM_LEFT);
		//turn.setText("Player "+C.actualTurn(/*p*/));
		b.setBottom(turn);
		//b.setLeft(removedBox.getPane());
		scene = new Scene(b, ScreenDim.getWidth(), ScreenDim.getHeight());
		scene.getStylesheets().addAll(BoardLayout.class.getResource("brownBoard.css").toExternalForm());
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
		
	}
	
	//public static void main(String[] args) {launch(args);}

	
}
