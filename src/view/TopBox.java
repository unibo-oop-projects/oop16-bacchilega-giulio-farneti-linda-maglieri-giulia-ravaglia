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
	private static TopBox TB;
	Scene scene;
	HBox topBox = new HBox();
	Label labelWhite = new Label();
	Label labelBlack = new Label();
	public Node display(String title) throws Exception{
		labelWhite.setAlignment(Pos.CENTER);
		labelBlack.setAlignment(Pos.CENTER_RIGHT);
		topBox.setPrefHeight(Utilities.HBOX_HEIGHT);
		topBox.setAlignment(Pos.TOP_RIGHT);
		topBox.setId("top-box");
		topBox.getChildren().addAll(labelWhite, labelBlack);
		scene = new Scene(topBox, ScreenDim.getWidth(), Utilities.HBOX_HEIGHT);
		//scene.getStylesheets().addAll(BoardLayout.class.getResource(OptionsMenu.getLog().boardChoice()+"Board.css").toExternalForm());
		scene.getStylesheets().addAll(this.getClass().getResource( "blackBoard.css").toExternalForm());
		return topBox;
	}
	
	public void setTextWhite(String s) {
		labelWhite.setText("Timer White:"+s);
	}
	
	public void setTextBlack(String s) {
		labelBlack.setText("Timer Black:"+s);
	}
	
	public static TopBox getLog() {
		if(TB == null) {
			TB = new TopBox() ;
		}
		
		return TB ;
	}
}
