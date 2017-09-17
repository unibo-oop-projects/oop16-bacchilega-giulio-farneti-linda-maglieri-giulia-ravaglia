package view;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import utilitiesView.Utilities;

public class BoardLayout extends Application {
	Stage stage;
	Scene scene;
	/* principal panel*/
	BorderPane b = new BorderPane();
	Chess chess;
	
	SideMenu verticalBox;
	@Override
	public void start(Stage arg0) throws Exception {
		this.stage = arg0;
		stage.setTitle("CHESSBOARD");
		chess = new Chess();
		verticalBox = new SideMenu();
		
		b.setRight(verticalBox.display("sideMenu")) ;
		b.setTop(TopBox.display("top"));
		b.setCenter(chess.display("ciao"));
		b.setBottom(BottomBox.display("bottom"));
		scene = new Scene(b, Utilities.BOARDSCENE_WIDTH, Utilities.BOARDSCENE_HEIGHT);
		scene.getStylesheets().addAll(BoardLayout.class.getResource("Board.css").toExternalForm());
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
		
	}
	
	public static void main(String[] args) {launch(args);}

	
}
