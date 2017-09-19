package view;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import utilitiesView.Utilities;
import utilitiesView.ScreenDimension.ScreenDim;

public class BoardLayout extends Application {
	Stage stage;
	Scene scene;
	/* principal panel*/
	BorderPane b = new BorderPane();
	private static Chess C = Chess.getLog(); 
	//private pawnsRemoved removedBox = new pawnsRemoved();
	
	SideMenu verticalBox;
	
	@Override
	public void start(Stage arg0) throws Exception {
		this.stage = arg0;
		stage.setTitle("CHESSBOARD");
		verticalBox = new SideMenu();
		
		/*ImageView iv = new ImageView(new Image(BoardLayout.class.getResource("/Menu/wallpaper.jpg").toExternalForm()));
		iv.setFitWidth(ScreenDim.getWidth());
		iv.setFitHeight(ScreenDim.getHeight());
		iv.setId("background-image");
		b.getChildren().add(iv);*/
		
		b.setRight(verticalBox.display("sideMenu")) ;
		b.setTop(TopBox.display("top"));
		b.setCenter(C.display("ciao"));
		//b.setLeft(removedBox.getPane());
		//b.setBottom(BottomBox.display("bottom"));
		scene = new Scene(b, ScreenDim.getWidth(), ScreenDim.getHeight());
		scene.getStylesheets().addAll(BoardLayout.class.getResource("brownBoard.css").toExternalForm());
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
		
	}
	
	//public static void main(String[] args) {launch(args);}

	
}
