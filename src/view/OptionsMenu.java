package view;
	
import controller.Controller;
import controller.ControllerImp;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.stage.Stage;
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


public class OptionsMenu extends Application {
	
	private Stage stage;
	private RadioButton standardChoice = new RadioButton();
	private RadioButton shadowChoice = new RadioButton();
	private RadioButton brownChoice = new RadioButton();
	private RadioButton blueChoice = new RadioButton();
	
	private static OptionsMenu OPTIONSMENU;
	
	@Override
	public void start(Stage primaryStage) {
		stage = primaryStage;
		stage.setTitle("CheckMate!");
		stage.getIcons().add(new Image(getClass().getResourceAsStream("/Menu/chessIcon.png")));
		
		GridPane gridBase = new GridPane();
		GridPane gridOptions = new GridPane();
		GridPane gridPawns = new GridPane();
		GridPane gridBoards = new GridPane();
		
		gridBase.add(gridOptions, 0, 1);
		gridBase.add(gridBoards, 1, 2);
		gridBase.add(gridPawns, 0, 2);
		
		gridBase.setAlignment(Pos.CENTER);
		gridBase.setHgap(2);
		gridBase.setVgap(2);
		
		Text scenetitle = new Text("Options");
		scenetitle.setId("title-text");
		gridBase.add(scenetitle, 0, 0);
		
		gridOptions.setAlignment(Pos.TOP_LEFT);
		gridOptions.setHgap(4);
		gridOptions.setVgap(2);
		
		Label lTimer = new Label("Timer: ");
		gridOptions.add(lTimer, 0, 0);
		CheckBox cbTimer = new CheckBox();
		cbTimer.setSelected(ControllerImp.getLog().getTime());
		gridOptions.add(cbTimer, 1, 0);
		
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
			
		
		final ToggleGroup pawnsGroup = new ToggleGroup();
		ImageView pawnsStandard = new ImageView(new Image(OptionsMenu.class.getResourceAsStream("/Pawns/Standard/b_Knight.png"), 80, 80, true, true));
		gridPawns.add(pawnsStandard, 0, 0);
		ImageView pawnsShadow = new ImageView(new Image(OptionsMenu.class.getResourceAsStream("/Pawns/Shadow/b_Knight.png"), 70, 70, true, true));
		gridPawns.add(pawnsShadow, 1, 0);
		standardChoice = new RadioButton();
		gridPawns.add(standardChoice, 0, 1);
		standardChoice.setToggleGroup(pawnsGroup);
		standardChoice.setSelected(true);
		gridPawns.add(shadowChoice, 1, 1);
		shadowChoice.setToggleGroup(pawnsGroup);
		
		final ToggleGroup boardsGroup = new ToggleGroup();
		gridBoards.setVgap(3);
		ImageView blueBoard = new ImageView(new Image(OptionsMenu.class.getResourceAsStream("/Menu/blueBoard.png"), 80, 80, true, true));
		gridBoards.add(blueBoard, 0, 0);
		ImageView brownBoard = new ImageView(new Image(OptionsMenu.class.getResourceAsStream("/Menu/brownBoard.png"), 80, 80, true, true));
		gridBoards.add(brownBoard, 2, 0);
		gridBoards.add(blueChoice, 0, 1);
		blueChoice.setToggleGroup(boardsGroup);
		blueChoice.setSelected(true);
		gridBoards.add(brownChoice, 1, 1);
		brownChoice.setToggleGroup(boardsGroup);
		
		Button home = new Button();
		home.setGraphic(new ImageView(new Image(OptionsMenu.class.getResourceAsStream("/Menu/home.png"), 40, 40, true, true)));
		gridBase.add(home, 1, 0);
		home.setOnAction(new EventHandler<ActionEvent> () {
			public void handle(ActionEvent e) {
				if (cbTimer.isSelected()) {
					ControllerImp.getLog().timeCheck();
				}
				if (cbMoves.isSelected()) {
					ControllerImp.getLog().movesCheck();
				}
				if (cbThreat.isSelected()) {
					ControllerImp.getLog().threatCheck();
				}
				if (cbSounds.isSelected()) {
					ControllerImp.getLog().soundsCheck();
				}
				BoardLayout.getLog().setColor(OptionsMenu.this.boardChoice());
				Chess.getLog().setPawnsStyle(OptionsMenu.this.pawnsChoice());
				MainMenu mainMenuInterface = new MainMenu();
				mainMenuInterface.start(primaryStage);
			}
			
		});
		
		Scene scene = new Scene(gridBase, 900, 550);
		stage.setScene(scene);
		
		scene.getStylesheets().add(MainMenu.class.getResource("InitialMenu.css").toExternalForm());
		
		primaryStage.show();
	}
	
	public static OptionsMenu getLog() {
		if (OPTIONSMENU == null) {
			OPTIONSMENU = new OptionsMenu();
		}
		return OPTIONSMENU;
	}
	
	public String pawnsChoice() {
		if (standardChoice.isSelected()) {
			return "Standard";
		}
		return "Shadow";
	}
	
	public String boardChoice() {
		if (brownChoice.isSelected()) {
			return "brown";
		}
		return "black";
	}
	
	
	public static void main(String[] args) {
		launch(args);
	}
}
