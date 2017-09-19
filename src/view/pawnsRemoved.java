package view;

import java.util.List;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import utilities.Pawn;
import utilities.PawnTypes;
import utilities.Players;

public class pawnsRemoved {
	
	AnchorPane pawnsPanel;
	
	public void pawnsDisplay(Players player, List<Pawn> listRemoved) {
		pawnsPanel = new AnchorPane();
		Pawn lastRemoved = listRemoved.get(listRemoved.size()-1);
		ImageView image = new ImageView(new Image(pawnsRemoved.class.getResourceAsStream(ChoiceBox.decodePlayer(player) + "_" + lastRemoved.getType().name() + ".png")));
		pawnsPanel.getChildren().add(image);
	}
	
	public AnchorPane getPane() {
		return pawnsPanel;
	}
	
	

}
