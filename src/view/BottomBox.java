package view;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import utilitiesView.Utilities;
public class BottomBox {
	
	public static Node display(String title) throws Exception{
		
		Scene scene;
		HBox bottomBox = new HBox();
		bottomBox.setPrefHeight(Utilities.HBOX_HEIGHT);
		bottomBox.setAlignment(Pos.CENTER);
		bottomBox.setId("horizontal-box");
		scene = new Scene(bottomBox, Utilities.BOARDSCENE_WIDTH, Utilities.HBOX_HEIGHT);
		scene.getStylesheets().addAll(BottomBox.class.getResource("Board.css").toExternalForm());
		return bottomBox;
	}


}
