package view;

import controller.ControllerImp;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import utilities.Players;
import utilitiesView.ScreenDimension.ScreenDim;
import utilitiesView.Utilities;

public class TopBox {
	private static TopBox TB;
	Scene scene;
	HBox topBox = new HBox(300);
	Label labelWhite = new Label();
	Label labelBlack = new Label();
	Label turn = new Label();
	//Players actualPlayer;
	public Node display(String title) throws Exception {
		labelWhite.setAlignment(Pos.TOP_CENTER);
		labelBlack.setAlignment(Pos.TOP_RIGHT);
		topBox.setPrefHeight(Utilities.HBOX_HEIGHT);
		topBox.setAlignment(Pos.TOP_RIGHT);
		turn.setAlignment(Pos.TOP_LEFT);
		topBox.setId("top-box");
		topBox.getChildren().add(turn);
		if(ControllerImp.getLog().getTime()){
		topBox.getChildren().addAll(labelWhite,labelBlack);
		}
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
	
	public void refresh(Players p) {
		if(p.equals(Players.playerWhite)){
			turn.setText("ActualPlayer: White");
		} else {
			turn.setText("ActualPlayer: Black");
		}
	}
	
	public static TopBox getLog() {
		if(TB == null) {
			TB = new TopBox() ;
		}
		
		return TB ;
	}
}
