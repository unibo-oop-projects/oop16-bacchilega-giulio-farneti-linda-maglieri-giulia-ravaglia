package view;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.fxml.FXMLLoader;

 
public class MainRulesBook extends Application {

	static AnchorPane root;

	@Override
	public void start(Stage primaryStage) {
		primaryStage.setTitle("CheckMate!");
		primaryStage.getIcons().add(new Image(getClass().getResourceAsStream("/Menu/chessIcon.png")));
		try {
			root = (AnchorPane)FXMLLoader.load(getClass().getResource("Index.fxml"));
			Scene scene = new Scene(root);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		launch(args);
	}
	
	public void openCapter1(Stage primaryStage) {
		try {
			root = FXMLLoader.load(getClass().getResource("Cap10.fxml"));
			Scene scene = new Scene(root);
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
}
