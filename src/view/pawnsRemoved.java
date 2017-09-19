package view;

import java.util.List;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import model.utilities.pawns.Pawn;
import view.ChoiceBox;
import utilities.Players;

public class PawnsRemoved {
	
	AnchorPane pawnsPanel;
	private final static PawnsRemoved PAWNS_REMOVED = new PawnsRemoved();
	
	public void pawnsDisplay(Players player, List<Pawn> listRemoved) {
		pawnsPanel = new AnchorPane();
		Pawn lastRemoved = listRemoved.get(listRemoved.size()-1);
		ImageView image = new ImageView(new Image(PawnsRemoved.class.getResourceAsStream( getColour() + "_" + lastRemoved.getType().name() + ".png")));
		pawnsPanel.getChildren().add(image);
	}
	
	public AnchorPane getPane() {
		return pawnsPanel;
	}
	
	public static PawnsRemoved getLog() {
		return PAWNS_REMOVED;
	}
	
	public char getColour() {
		if (Chess.class.getActualPlayer().equals(Players.playerWhite))
			return 'b';
		else
			return 'w';
	}

}
