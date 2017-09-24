package view;

import java.util.List;
import java.util.Map;
import java.util.Set;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.utilities.*;
import model.utilities.pawns.Pawn;
import utilities.Pair;
import utilities.Players;
import utilitiesView.Utilities;

public class PawnsRemoved {

    private HBox removedPanel = new HBox();
    private final static PawnsRemoved PAWNS_REMOVED = new PawnsRemoved();
    private VBox blackPanel;
    private VBox whitePanel;

    public PawnsRemoved() {
        blackPanel = new VBox();
        whitePanel = new VBox();
        blackPanel.setAlignment(Pos.TOP_LEFT);
        whitePanel.setAlignment(Pos.TOP_RIGHT);
        removedPanel.getChildren().addAll(blackPanel, whitePanel);
    }

    public void pawnsDisplay (Map <Players,Set<Pair<Pawn, Integer>>> map) {
        resetPanel();
        System.out.println(map);
        for (Players p : map.keySet()) {
            String s = p.equals(Players.playerWhite) ? "w_" : "b_";
            for (Pair<Pawn, Integer> pw : map.get(p)) {
                String path = new String();
                path = "/Pawns/" + Chess.getLog().getPawnStyle() + "/" + s + pw.getX().getType() + ".png";
                ImageView image = new ImageView(new Image(PawnsRemoved.class.getResourceAsStream(path), Utilities.MENU_ICON, Utilities.MENU_ICON, true, true));
                for (int i = 0; i < pw.getY(); i++) {
                    if (p.equals(Players.playerBlack)) {
                        System.out.println(path);
                        blackPanel.getChildren().add(image);
                    }
                    else {
                        System.out.println(path);
                        whitePanel.getChildren().add(image);
                    }
                }
            }
        }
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
