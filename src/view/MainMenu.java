package view;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;


public class MainMenu extends Application {
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("CheckMate!");

        BorderPane border = new BorderPane();
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.add(border, 0, 0);
		
		
		Text scenetitle = new Text("Welcome on CheckMate!");
		scenetitle.setId("title-text");
		border.setTop(scenetitle);
		
		
		VBox vBtn = new VBox(20);
		vBtn.setPrefSize(160, 60);
		vBtn.setAlignment(Pos.BOTTOM_CENTER);
		
		Button bPlay = new Button("Play");
		bPlay.setMinSize(vBtn.getPrefWidth(), vBtn.getPrefHeight());
		Button bOptions = new Button("Options");
		bOptions.setMinSize(vBtn.getPrefWidth(), vBtn.getPrefHeight());
		Button bCredits = new Button("Credits");
		bCredits.setMinSize(vBtn.getPrefWidth(), vBtn.getPrefHeight());
		
		vBtn.getChildren().add(bPlay);
		vBtn.getChildren().add(bOptions);
		vBtn.getChildren().add(bCredits);
		border.setRight(vBtn);
		
		/*ImageView chessImage = new ImageView(new Image(getClass().getResource("/Images/chessImage.jpg").toExternalForm()));
		chessImage.setFitHeight(300);
		chessImage.setFitWidth(300);
		chessImage.setPreserveRatio(true);
		chessImage.setSmooth(true);*/
		
		//border.setLeft(chessImage);
		
		Scene scene = new Scene(grid, 900, 550);
		primaryStage.setScene(scene);
		
		scene.getStylesheets().add(MainMenu.class.getResource("InitialMenu.css").toExternalForm());
		
		
		
		/*
		
		String musicFile = "music.mp3";
		Media sound = new Media(new File(musicFile).toURI().toString());
		MediaPlayer mediaPlayer = new MediaPlayer(sound);
		mediaPlayer.play();
		
		
		*/
		
		
		
		
		primaryStage.show();
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}