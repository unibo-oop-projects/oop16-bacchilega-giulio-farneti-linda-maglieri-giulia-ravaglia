package view;

import java.util.List;
import java.util.Map;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import model.utilities.pawns.Pawn;
import utilities.Players;

public class PawnsRemoved {

	private HBox removedPanel = new HBox();
	private final static PawnsRemoved PAWNS_REMOVED = new PawnsRemoved();
	private VBox blackPanel;
	private VBox whitePanel;

	/*public void pawnsDisplay(Players player, List<Pawn> listRemoved) {
		Pawn lastRemoved = listRemoved.get(listRemoved.size()-1);
		ImageView image = new ImageView(new Image(PawnsRemoved.class.getResourceAsStream(  + "_" + lastRemoved.getType().name() + ".png")));
		removedPanel.getChildren().add(image);
	}*/
	
	public PawnsRemoved() {
		blackPanel = new VBox();
		whitePanel = new VBox();
		blackPanel.setAlignment(Pos.TOP_LEFT);
		whitePanel.setAlignment(Pos.TOP_RIGHT);
		removedPanel.getChildren().addAll(blackPanel, whitePanel);
		
	}

	public void pawnsDisplay (Map <Players,List<Pawn>> map) {
		resetPanel();
		for (Players p : map.keySet()) {
			String s = p.equals(Players.playerWhite) ? "w_" : "b_";
			for (Pawn pw : map.get(p)) {
				String path = new String();
				
				path = "/Pawns/" + Chess.getLog().getPawnStyle() +"/"+s + pw.getType().name() + ".png";
				System.out.println(path);
				ImageView image = new ImageView(new Image(PawnsRemoved.class.getResourceAsStream(path), 60, 60, true, true));
			    if (p.equals(Players.playerBlack))
			    	blackPanel.getChildren().add(image);
			    else 
			    	whitePanel.getChildren().add(image);
			}
		}
		System.out.println("\n\n");
	}

	public static PawnsRemoved getLog() {
		return PAWNS_REMOVED;
	}
	
	public void resetPanel() {
		blackPanel.getChildren().clear();
		whitePanel.getChildren().clear();
	}
	
	public HBox getPane() {
		removedPanel.setPrefWidth(150);
		removedPanel.setId("pawns-removed");
		return removedPanel;
	}

}
