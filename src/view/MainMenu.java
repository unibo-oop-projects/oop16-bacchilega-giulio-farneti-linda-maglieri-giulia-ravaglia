package view;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import view.OptionsMenu;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import controller.Controller;
import controller.ControllerImp;


public class MainMenu extends Application {
	
	Stage stage;
    @Override
    public void start(Stage primaryStage) {
    	this.stage = primaryStage;
        stage.setTitle("CheckMate!");
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/Menu/chessIcon.png")));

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
		
		bPlay.setOnAction(new EventHandler<ActionEvent>() {
	        public void handle(ActionEvent e) {
			        BoardLayout chessBoard = new BoardLayout();
			        try {
						//Application.launch(BoardLayout.class);
			        	chessBoard.start(primaryStage);
					} catch (Exception e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
			        ControllerImp.getLog().gameStart();
			}
		});
		
		bOptions.setOnAction(new EventHandler<ActionEvent>() {
	        public void handle(ActionEvent e) {
			        OptionsMenu optionInterface = new OptionsMenu();
			        optionInterface.start(primaryStage);
			}
		});
		
		bCredits.setOnAction(new EventHandler<ActionEvent>() {
	        public void handle(ActionEvent e) {
			        Credits creditsInterface = new Credits();
			        creditsInterface.start(primaryStage);
			}
		});
		
		vBtn.getChildren().add(bPlay);
		vBtn.getChildren().add(bOptions);
		vBtn.getChildren().add(bCredits);
		border.setRight(vBtn);
		
		ImageView chessImage = new ImageView(new Image(getClass().getResource("/menu/chessImage.jpg").toExternalForm()));
		chessImage.setFitHeight(300);
		chessImage.setFitWidth(300);
		
		border.setLeft(chessImage);
		
		Scene scene = new Scene(grid, 900, 550);
		stage.setScene(scene);
		
		scene.getStylesheets().add(MainMenu.class.getResource("InitialMenu.css").toExternalForm());
		
		
		stage.show();
	}
    
    public Stage getPrimaryStage(){
    	return this.getPrimaryStage();
    }
	
	public static void main(String[] args) {
		launch(args);
	}
}