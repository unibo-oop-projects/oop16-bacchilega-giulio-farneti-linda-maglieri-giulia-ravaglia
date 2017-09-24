package view;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.stage.Modality;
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

import java.util.ArrayList;
import java.util.List;

import controller.Controller;
import controller.ControllerImp;
import controller.MainApplication;


public class MainMenu extends Application {

    private Stage stage;
    private List<Button> buttons = new ArrayList<>();
    private BorderPane border;
    private Text scenetitle;
    private VBox bBox;
    private ImageView chessImage;
    private Scene scene;

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        stage.setTitle("CheckMate!");
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/Menu/chessIcon.png")));

        border = new BorderPane();
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.add(border, 0, 0);
<<<<<<< HEAD
		
		
		Text scenetitle = new Text("Welcome on CheckMate!");
		scenetitle.setId("title-text");
		border.setTop(scenetitle);
		
		
		VBox vBtn = new VBox(20);
		vBtn.setPrefSize(160, 60);
		vBtn.setAlignment(Pos.BOTTOM_CENTER);
		
		for (int i = 0; i < 3; i++) {
			Button btn = new Button();
			btn.setMinSize(vBtn.getPrefWidth(), vBtn.getPrefHeight());
			switch(i) {
				case 0:
					btn.setText("Play");
					break;
				case 1:
					btn.setText("Options");
					break;
				case 2:
					btn.setText("Credits");
					break;
				default:
					btn.setText("");
			}
			buttons.add(btn);
			
			btn.setOnAction(new EventHandler<ActionEvent>() {
				@Override
				public void handle(ActionEvent event) {
					int idx = buttons.indexOf(event.getSource());
					switch(idx) {
						case 0: 
							ControllerImp.getLog().gameStart();
							primaryStage.close();
							break;
						case 1:
							OptionsMenu optionInterface = new OptionsMenu();
							optionInterface.start(primaryStage);
							break;
						case 2:
							Credits creditsInterface = new Credits();
							creditsInterface.start(primaryStage);
							break;
					}
				}
			});
		}
		
		vBtn.getChildren().addAll(buttons);
		border.setCenter(vBtn);
		
	
		Button close = new Button();
		close.setGraphic(new ImageView(new Image(OptionsMenu.class.getResourceAsStream("/Menu/close.png"), 40, 40, true, true)));
		border.setBottom(close);
		BorderPane.setAlignment(close, Pos.BOTTOM_LEFT);
		close.setOnAction(new EventHandler<ActionEvent> () {
			public void handle(ActionEvent e) {
				primaryStage.close();
			}
			
		});
		
		//ImageView chessImage = new ImageView(new Image(getClass().getResource("/menu/chessImage.jpg").toExternalForm()));
		//chessImage.setFitHeight(300);
		//chessImage.setFitWidth(300);
		
		//border.setLeft(chessImage);
		
		Scene scene = new Scene(grid, 900, 550);
		stage.setScene(scene);
		
		scene.getStylesheets().add(MainMenu.class.getResource("InitialMenu.css").toExternalForm());
		
		
		stage.show();
	}
    
=======

        scenetitle = new Text("Welcome on CheckMate!");
        scenetitle.setId("title-text");
        border.setTop(scenetitle);

        bBox = new VBox(20);
        bBox.setPrefSize(160, 60);
        bBox.setAlignment(Pos.BOTTOM_CENTER);

        for (int i = 0; i < 4; i++) {
            Button btn = new Button();
            btn.setMinSize(bBox.getPrefWidth(), bBox.getPrefHeight());
            switch(i) {
                case 0:
                    btn.setText("Play");
                    break;
                case 1:
                    btn.setText("Options");
                    break;
                case 2:
                    btn.setText("Credits");
                    break;
                case 3:
                    btn.setText("Exit");
                    break;
                default:
            }
            buttons.add(btn);
            btn.setOnAction(e -> this.actionPerformed(e));
        }

        bBox.getChildren().addAll(buttons);
        bBox.setAlignment(Pos.BOTTOM_RIGHT);
        border.setCenter(bBox);

        chessImage = new ImageView(new Image(getClass().getResource("/menu/chess2.png").toExternalForm()));
        chessImage.setFitHeight(300);
        chessImage.setFitWidth(300);

        border.setLeft(chessImage);

        scene = new Scene(grid, 900, 550);
        stage.setScene(scene);

        scene.getStylesheets().add(MainMenu.class.getResource("InitialMenu.css").toExternalForm());
        stage.show();
    }

    public void actionPerformed(ActionEvent e) {
        int idx = buttons.indexOf(e.getSource());
        switch(idx) {
            case 0: 
                ControllerImp.getLog().gameStart();
                stage.close();
                break;
            case 1:
                OptionsMenu optionInterface = new OptionsMenu();
                optionInterface.start(stage);
                break;
            case 2:
                Credits creditsInterface = new Credits();
                creditsInterface.start(stage);
                break;
            case 3:
                stage.close();
                break;
            default:
        }
    }


>>>>>>> LindaDevelopView
    public Stage getPrimaryStage(){
        return this.getPrimaryStage();
    }
}