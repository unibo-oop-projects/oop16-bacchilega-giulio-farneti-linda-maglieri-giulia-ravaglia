package view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Stage1 extends Application {
	
	Stage stage;
	Scene scene;
	BorderPane b = new BorderPane();
	Button b1 = new Button("Win!");
	ChoiceBox c = new ChoiceBox();

	@Override
	public void start(Stage arg0) throws Exception {
		// TODO Auto-generated method stub
		
	
		this.stage = arg0;
		b.setCenter(b1);
		b1.setOnAction(e -> {this.stage.close(); VictoryPanel.display("victory panel"); });
		
		scene = new Scene(b, 400, 400);
		this.stage.setScene(scene);

		stage.show();
	}
	
	public static void main(String[] args){
		launch(args);
	}

}
