package view;

import java.util.List;
import java.util.Map;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import model.utilities.pawns.Pawn;
import utilities.Players;

public class PawnsRemoved {

	VBox removedPanel;
	private final static PawnsRemoved PAWNS_REMOVED = new PawnsRemoved();

	/*public void pawnsDisplay(Players player, List<Pawn> listRemoved) {
		pawnsPanel = new AnchorPane();
		Pawn lastRemoved = listRemoved.get(listRemoved.size()-1);
		ImageView image = new ImageView(new Image(PawnsRemoved.class.getResourceAsStream( getColour(player) + "_" + lastRemoved.getType().name() + ".png")));
		pawnsPanel.getChildren().add(image);
	}*/

	public void pawnsDisplay (Map <Players,List<Pawn>> map) {
		removedPanel = new VBox();
		AnchorPane blackPanel = new AnchorPane();
		AnchorPane whitePanel = new AnchorPane();
		
		for (Players p : map.keySet()) {
			if (p.equals(Players.playerBlack)) {
				for (int i = 0; i < map.get(p).size(); i++) {
					ImageView image = new ImageView(new Image(PawnsRemoved.class.getResourceAsStream("b_" + map.get(p).get(i).getType().name() + ".png"), 40, 40, true, true));
					blackPanel.getChildren().add(image);
				}
			} else {
				for (int i = 0; i < map.get(p).size(); i++) {
					ImageView image = new ImageView(new Image(PawnsRemoved.class.getResourceAsStream("w_" + map.get(p).get(i).getType().name() + ".png"), 40, 40, true, true));
					whitePanel.getChildren().add(image);
				}
			}
		}
		
		removedPanel.getChildren().addAll(blackPanel, whitePanel);
	}

	public static PawnsRemoved getLog() {
		return PAWNS_REMOVED;
	}
	
	public VBox getPane() {
		return removedPanel;
	}

}
