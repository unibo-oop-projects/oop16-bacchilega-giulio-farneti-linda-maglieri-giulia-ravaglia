package view;

import java.util.List;
import java.util.Map;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.utilities.pawns.Pawn;
import utilities.Players;

public class PawnsRemoved {

	private VBox removedPanel = new VBox();
	private final static PawnsRemoved PAWNS_REMOVED = new PawnsRemoved();
	private AnchorPane blackPanel;
	private AnchorPane whitePanel;

	/*public void pawnsDisplay(Players player, List<Pawn> listRemoved) {
		Pawn lastRemoved = listRemoved.get(listRemoved.size()-1);
		ImageView image = new ImageView(new Image(PawnsRemoved.class.getResourceAsStream(  + "_" + lastRemoved.getType().name() + ".png")));
		removedPanel.getChildren().add(image);
	}*/

	public void pawnsDisplay (Map <Players,List<Pawn>> map) {
		blackPanel = new AnchorPane();
		whitePanel = new AnchorPane();
		for (Players p : map.keySet()) {
			if (p.equals(Players.playerBlack)) {
				
				for (int i = 0; i < map.get(p).size(); i++) {
					String path = new String();
					path = "/Pawns/Standard/b_" + map.get(p).get(i).getType().name() + ".png";
					System.out.println(path);
					ImageView image = new ImageView(new Image(PawnsRemoved.class.getResourceAsStream(path), 60, 60, true, true));
				    blackPanel.getChildren().add(image);
				}
				
			} else {
				
				for (int i = 0; i < map.get(p).size(); i++) {
					String path = new String();
					path = "/Pawns/Standard/w_" + map.get(p).get(i).getType().name() + ".png";
					System.out.println(path);
					ImageView image = new ImageView(new Image(PawnsRemoved.class.getResourceAsStream(path), 60, 60, true, true));
                    whitePanel.getChildren().add(image);
				}
			}
		}
		System.out.println("\n\n");
		removedPanel.getChildren().addAll(blackPanel, whitePanel);
	}

	public static PawnsRemoved getLog() {
		return PAWNS_REMOVED;
	}
	
	public VBox getPane() {
		removedPanel.setPrefWidth(150);
		removedPanel.setId("pawns-removed");
		return removedPanel;
	}

}
