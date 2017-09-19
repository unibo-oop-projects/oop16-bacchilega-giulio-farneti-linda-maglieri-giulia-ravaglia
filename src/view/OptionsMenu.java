package view;
	
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import view.MainMenu;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;

// manca la scelta di scacchiera e pedine

public class OptionsMenu extends Application {
	
	Stage stage;
	
	@Override
	public void start(Stage primaryStage) {
		stage = primaryStage;
		stage.setTitle("CheckMate!");
		stage.getIcons().add(new Image(getClass().getResourceAsStream("/Menu/chessIcon.png")));
		
		GridPane gridExt = new GridPane();
		GridPane gridInt = new GridPane();
		gridExt.setAlignment(Pos.CENTER);
		gridInt.setAlignment(Pos.TOP_LEFT);
		gridExt.add(gridInt, 2, 4);
		gridExt.setHgap(10);
		gridExt.setVgap(10);
		
		Text scenetitle = new Text("Options");
		scenetitle.setId("title-text");
		gridExt.add(scenetitle, 2, 0);
		
		Label lTimer = new Label("Timer: ");
		gridInt.add(lTimer, 0, 0);
		CheckBox cbTimer = new CheckBox();
		cbTimer.setSelected(false);
		gridInt.add(cbTimer, 1, 0);
		
		Label lMoves = new Label("Possible moves: ");
		gridInt.add(lMoves, 0, 1);
		CheckBox cbMoves = new CheckBox();
		cbTimer.setSelected(false);
		gridInt.add(cbMoves, 1, 1);
		
		Label lThreat = new Label("Threatened pawns: ");
		gridInt.add(lThreat, 0, 2);
		CheckBox cbThreat = new CheckBox();
		cbThreat.setSelected(false);
		gridInt.add(cbThreat, 1, 2);
		
		Label lSounds = new Label("Sounds: ");
		gridInt.add(lSounds, 0, 3);
		CheckBox cbSounds = new CheckBox();
		cbSounds.setSelected(false);
		gridInt.add(cbSounds, 1, 3);
		
		
		Button bReturn = new Button("Back to main menu");
		gridExt.add(bReturn, 6, 6);	
		bReturn.setOnAction(new EventHandler<ActionEvent>() {
			public void handle(ActionEvent e) {
				System.out.println("Return to main menu");
				MainMenu mainMenuInterface = new MainMenu();
				mainMenuInterface.start(primaryStage);
			}
		});
		
		Scene scene = new Scene(gridExt, 900, 550);
		stage.setScene(scene);
		
		scene.getStylesheets().add(MainMenu.class.getResource("InitialMenu.css").toExternalForm());
		
		stage.show();
	}
	
	public Stage getPrimaryStage() {
		return stage;
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
