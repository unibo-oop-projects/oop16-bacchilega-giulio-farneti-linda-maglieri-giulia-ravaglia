package view;
	
import controller.Controller;
import controller.ControllerImp;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;


public class OptionsGame extends Application {
	
	private Stage stage;
	
	@Override
	public void start(Stage primaryStage) {
		stage = primaryStage;
		stage.setTitle("CheckMate!");
		stage.initStyle(StageStyle.UNDECORATED);
		stage.getIcons().add(new Image(getClass().getResourceAsStream("/Menu/chessIcon.png")));
		
		GridPane gridBase = new GridPane();
		gridBase.setId("game-root");
		GridPane gridOptions = new GridPane();
		
		gridBase.add(gridOptions, 0, 1);
		
		gridBase.setAlignment(Pos.CENTER);
		gridBase.setHgap(3);
		gridBase.setVgap(2);
		
		Text scenetitle = new Text("Options\n");
		scenetitle.setId("title-text");
		gridBase.add(scenetitle, 0, 0);
		
		gridOptions.setAlignment(Pos.TOP_LEFT);
		gridOptions.setHgap(3);
		gridOptions.setVgap(2);
		
		Label lMoves = new Label("Possible moves: ");
		gridOptions.add(lMoves, 0, 1);
		CheckBox cbMoves = new CheckBox();
		cbMoves.setSelected(ControllerImp.getLog().getMoves());
		gridOptions.add(cbMoves, 1, 1);
		
		Label lThreat = new Label("Threatened pawns: ");
		gridOptions.add(lThreat, 0, 2);
		CheckBox cbThreat = new CheckBox();
		cbThreat.setSelected(ControllerImp.getLog().getThreat());
		gridOptions.add(cbThreat, 1, 2);
		
		Label lSounds = new Label("Sounds: ");
		gridOptions.add(lSounds, 0, 3);
		CheckBox cbSounds = new CheckBox();
		cbSounds.setSelected(ControllerImp.getLog().getSound());
		gridOptions.add(cbSounds, 1, 3);
		
		Button home = new Button("Back to the game");
		gridBase.add(home, 2, 2);
		home.setOnAction(new EventHandler<ActionEvent> () {
			public void handle(ActionEvent e) {
				if (cbMoves.isSelected()) {
					ControllerImp.getLog().movesCheck();
				}
				if (cbThreat.isSelected()) {
					ControllerImp.getLog().threatCheck();
				}
				if (cbSounds.isSelected()) {
					ControllerImp.getLog().soundsCheck();
				}
				primaryStage.close();
				//Apri la scacchiera
			}
			
		});
		
		Scene scene = new Scene(gridBase, 600, 450);
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.setScene(scene);
		
		scene.getStylesheets().add(MainMenu.class.getResource("InitialMenu.css").toExternalForm());
		
		primaryStage.show();
	}
	
	public Stage getPrimaryStage() {
		return stage;
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
