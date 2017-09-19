package view;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import utilitiesView.ScreenDimension.ScreenDim;
import utilitiesView.Utilities;

public class TopBox {
	
	public static Node display(String title) throws Exception{
		
		Scene scene;
		HBox topBox = new HBox();
		topBox.setPrefHeight(Utilities.HBOX_HEIGHT);
		topBox.setAlignment(Pos.TOP_RIGHT);
		Image gif = new Image(BoardLayout.class.getResource("/image/cl2.gif").toExternalForm());
		ImageView gifView = new ImageView(gif);
		Label gifLabel = new Label();
		gifLabel.setGraphic(gifView);
		topBox.getChildren().add(gifLabel);
		//topBox.setId("horizontal-box");
		scene = new Scene(topBox, ScreenDim.getWidth(), Utilities.HBOX_HEIGHT);
		scene.getStylesheets().addAll(TopBox.class.getResource("brownBoard.css").toExternalForm());
		return topBox;
	}

}
