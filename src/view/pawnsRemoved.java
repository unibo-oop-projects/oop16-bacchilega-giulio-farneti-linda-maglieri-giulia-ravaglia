package view;

import java.util.List;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import model.utilities.pawns.Pawn;
import view.ChoiceBox;
import utilities.Players;

public class pawnsRemoved {
	
	AnchorPane pawnsPanel;
	private final static pawnsRemoved PAWNS_REMOVED = new pawnsRemoved();
	
	public void pawnsDisplay(Players player, List<Pawn> listRemoved) {
		pawnsPanel = new AnchorPane();
		Pawn lastRemoved = listRemoved.get(listRemoved.size()-1);
		ImageView image = new ImageView(new Image(pawnsRemoved.class.getResourceAsStream(ChoiceBox.decodePlayer(player) + "_" + lastRemoved.getType().name() + ".png")));
		pawnsPanel.getChildren().add(image);
	}
	
	public AnchorPane getPane() {
		return pawnsPanel;
	}
	
	public static pawnsRemoved getLog() {
		return PAWNS_REMOVED;
	}
	
	

}
