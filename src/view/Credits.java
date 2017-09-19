package view;
	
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
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;


public class Credits extends Application {
	
	Stage stage;
	
	@Override
	public void start(Stage primaryStage) {
	    primaryStage.setTitle("CheckMate!");
	    primaryStage.getIcons().add(new Image(getClass().getResourceAsStream("/Menu/chessIcon.png")));

		
		GridPane panel = new GridPane();
		panel.setHgap(2);
		panel.setVgap(2);
		panel.setAlignment(Pos.CENTER);
		
		Text scenetitle = new Text("Credits");
		panel.add(scenetitle, 0, 0);
		scenetitle.setId("title-text");
		BorderPane.setAlignment(scenetitle, Pos.BOTTOM_CENTER);
		Label text = new Label("\nModel : Giulio Bacchilega\nController : Alex Ravaglia\nView : Giulia Maglieri\n\t   Linda Farneti");
		panel.add(text, 0, 1);
		BorderPane.setAlignment(text, Pos.BOTTOM_CENTER);
		
		Button home = new Button();
		home.setGraphic(new ImageView(new Image(OptionsMenu.class.getResourceAsStream("/Menu/home.png"), 40, 40, true, true)));
		panel.add(home, 1, 0);
		home.setOnAction(new EventHandler<ActionEvent> () {
			public void handle(ActionEvent e) {
				MainMenu mainMenuInterface = new MainMenu();
				mainMenuInterface.start(primaryStage);
			}
			
		});

		
		Scene scene = new Scene(panel, 900, 550);
		primaryStage.setScene(scene);
		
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
