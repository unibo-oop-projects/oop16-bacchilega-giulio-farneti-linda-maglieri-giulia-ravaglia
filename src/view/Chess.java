package view;
import java.util.HashMap;

import java.util.List;
import java.util.Map;
import java.util.Set;

import controller.ControllerImp;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import model.Chessboard;
import model.utilities.pawns.Pawn;
import model.utilities.pawns.PawnTypes;
import utilities.*;
import utilities.Players;
import utilitiesView.Utilities;

public class Chess  {
	
	private static Chess chess = new Chess();
	
	Map<Pair<Integer,Integer>, Button> coordinateMap;
	Map<Button,Pair<Integer,Integer>> button;
	private ChoiceBox choice = new ChoiceBox();
	Players actualPlayer = null;
	private String style;
	

	public Node display(String title) throws Exception {
		
		//Stage stage = new Stage();
		Scene scene;
		button = new HashMap<>();
		StackPane s = new StackPane();
		GridPane g= new GridPane();
		DropShadow shadow = new DropShadow();
		 coordinateMap = new HashMap<>();
		 //List<Piece> listOfPiece = new ArrayList<>();
		 //Piece piece;
		// Pair<Integer,Integer> pair = null;
		//Pair<Integer,Integer> stored = null;
		g.setPrefSize(Utilities.WIDTH_CHESSBOARD, Utilities.HEIGHT_CHESSBOARD);
		
		for(int column = (int) (Utilities.NUMBER_OF_TILE - 1) ; column >= 0 ; column--){
			for(int row = 0 ; row < Utilities.NUMBER_OF_TILE ; row++){
				Button b = new Button();
				if((row+column) % 2 == 0){
					b.setId("light-chess-button");
				} else {
					b.setId("dark-chess-button");
				}
				Pair<Integer,Integer> p = new Pair<Integer,Integer>(row,column);
				button.put(b, p);
				this.coordinateMap.put(p, b);
				b.setPrefSize(Utilities.WIDTH_TILE, Utilities.HEIGHT_TILE);
				g.add(b, row, (int) (Utilities.NUMBER_OF_TILE-column));
				b.setOnAction(new EventHandler<ActionEvent>() {

					@Override
					public void handle(ActionEvent event) {
						/* dice al controller la coordinata corrente*/
						ControllerImp.getLog().onChessboardHit(button.get(event.getSource()));
					}
				});
				b.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent> () {

					@Override
					public void handle(MouseEvent event) {b.setEffect(shadow);} });
						b.addEventHandler(MouseEvent.MOUSE_EXITED, new EventHandler<MouseEvent> () {
					@Override
					public void handle(MouseEvent event) { b.setEffect(null);}});
			}
		}
		g.setAlignment(Pos.CENTER);
		s.getChildren().add(g);
		scene = new Scene(s,Utilities.WIDTH_CHESSBOARD, Utilities.HEIGHT_CHESSBOARD);
		scene.getStylesheets().addAll(BoardLayout.class.getResource(OptionsMenu.getLog().boardChoice()+"Board.css").toExternalForm());
		this.setPawn();
		//stage.setScene(scene);
		//stage.show();
		return g;
	}
	
	public void reset(){
		for(Button b: this.coordinateMap.values() ){
			b.setGraphic(null);
		}
	}
	public void setPawnsIntoChessBoard(Map<Players, List<Pawn>> map){
		for(Players p : map.keySet()){
			for(Pawn pw : map.get(p)){
				this.coordinateMap.get(pw.getActualPosition()).setGraphic(this.getGraphic(pw.getPlayer(), pw.getType()));
			}
		}
	}
	
	public void setPawn(){
		for(Players p : Chessboard.getLog().getMapOfPlayers().keySet()){
			for(Pawn pw : Chessboard.getLog().getMapOfPlayers().get(p)){
				this.coordinateMap.get(pw.getActualPosition()).setGraphic(this.getGraphic(pw.getPlayer(), pw.getType()));
			}
		}
	}
	
	public void setNextMove(Pawn p , Pair<Integer,Integer> startPosition , Pair<Integer,Integer> endPosition){
		this.coordinateMap.get(startPosition).setGraphic(null);
		this.coordinateMap.get(endPosition).setGraphic(this.getGraphic(p.getPlayer(), p.getType()));
	}
	
	public void removePawn(Pair<Integer,Integer> endPosition){
		
		this.coordinateMap.get(endPosition).setGraphic(null);
		
		
	}
	
	public void setPawnsStyle(String s){
		System.out.println(s);
		this.style = s;
	}
	
	public String getPawnStyle(){
		if (this.style == null){
			this.style = "Standard";
		}
		return this.style;
	}
	
	private ImageView getGraphic(Players p, PawnTypes type ){
		String v = "/Pawns/"+this.getPawnStyle()+"/";
		String s =p.equals(Players.playerWhite) ? "w_"+type+".png" : "b_"+type+".png"; 
		v = v.concat(s);
		ImageView iv = new ImageView(new Image(Chess.class.getResource(v).toExternalForm()));
		iv.setFitWidth(Utilities.DIMENSION);
		iv.setFitHeight(Utilities.DIMENSION);
		return iv;
	}

	/* method who shows all the threatened pawns*/
	public void showThreatenedPawns(Set<Pair<Integer,Integer>> set){
		for(Pair<Integer, Integer> pair : set){
			this.coordinateMap.get(pair).setId("button-threatenedPawns");
		}
	}
	
	/* method who shows all the possibles moves for one chosen pawn*/
	public void showAllowedMoves(Set<Pair<Integer,Integer>> set1){
		for(Pair<Integer,Integer> pair : set1){
			this.coordinateMap.get(pair).setId("button-allowedMoves");
		}
	}
	
	public void repaintTable(){
		for(int column = (int) (Utilities.NUMBER_OF_TILE-1); column >= 0 ; column--){
			for(int row = 0; row < Utilities.NUMBER_OF_TILE; row++){
				Pair<Integer, Integer> pair = new Pair<> (row,column);
				//Button b = new Button();
				if((row+column) % 2 == 0){
					this.coordinateMap.get(pair).setId("light-chess-button");
				}else {
					this.coordinateMap.get(pair).setId("dark-chess-button");
				}
				//b.setPrefSize(grid.getPrefWidth()/WIDTH_SIZE, grid.getPrefHeight()/HEIGHT_SIZE );
			}
		}
	}
	
	/* scacco matto*/
	public void checkMate(Players p){
		VictoryPanel.display("Victory Panel");
	}
	
	/* pannello che compare quando il re è sotto scacco*/
	public void checkMated(Players p){
		ChessBox.show();
	}
	
	/* mostra il pannello per scegliere una nuova pedina*/
	public void changePawnWith(){
		choice.show(this.actualPlayer);
	}
	
	/* pannello che compare quando il tempo è finito*/
	public void timeIsUp(Players p){
		TimeUp.show();
	}
	
	public String actualTurn(Players p){
		BoardLayout.getLog().refresh(p);
		if(p.equals(Players.playerWhite)){
			this.actualPlayer = p;
			return  "White";
		
		}else{
			this.actualPlayer = p;
			return "Black";
		}
		//return "White";
	}
	
	public Players getActualPlayer(){
		
		return this.actualPlayer;
		
	}
	
	public static Chess getLog(){
		if(chess == null){
			 chess = new Chess();
		}
		return chess;
	}
	//public static void main (String[] args) {launch(args);}
}
