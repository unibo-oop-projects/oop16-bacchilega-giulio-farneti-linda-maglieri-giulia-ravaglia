package view;
import javafx.animation.PauseTransition;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;
public class VictoryPanel {
	
	
	public static void display (String title)  {
		
		Stage stage = new Stage();
		Scene scene;
		StackPane s = new StackPane();
		
		
		scene = new Scene(s, 500,400);
		
		Image image = new Image("background.jpg");
		ImageView iv = new ImageView(image);
		Image gifVictory = new Image("/icons/tromba.gif");
		ImageView ivGif = new ImageView(gifVictory);
		
		
		iv.setFitWidth(500);
		iv.setFitHeight(400);
		s.getChildren().addAll(iv, ivGif);
		
		
		
		PauseTransition pause = new PauseTransition(Duration.millis(9000));
		pause.setOnFinished( e -> {stage.hide();});
		pause.play();
		/*barra di stato nascosta*/
		stage.initStyle(StageStyle.UNDECORATED);
		stage.setScene(scene);
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.showAndWait();
	}
}
