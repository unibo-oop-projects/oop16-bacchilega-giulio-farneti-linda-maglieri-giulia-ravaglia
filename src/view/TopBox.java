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
		topBox.setId("top-box");
		scene = new Scene(topBox, ScreenDim.getWidth(), Utilities.HBOX_HEIGHT);
		//scene.getStylesheets().addAll(BoardLayout.class.getResource(OptionsMenu.getLog().boardChoice()+"Board.css").toExternalForm());
		return topBox;
	}

}
