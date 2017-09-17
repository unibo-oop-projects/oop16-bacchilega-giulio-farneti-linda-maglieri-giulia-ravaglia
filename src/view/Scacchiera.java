package view;


import java.util.HashMap;

import java.util.List;
import java.util.Map;
import java.util.Set;

import controller.ControllerImp;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import utilities.Pair;
import utilities.Pawn;
import utilities.Players;

public class Scacchiera extends Application {
	
	 
	 private final static ControllerImp C = ControllerImp.getLog();
	 private final static Scacchiera SCACCHIERA = new Scacchiera();
	 private final static int WIDTH_SIZE = 8;
	 private final static int HEIGHT_SIZE = 8;
	 private final static int DIMENSION = 45;
	 private Stage stage;
	 Scene scene;
	 BorderPane border = new BorderPane();
	 StackPane pane = new StackPane();
	 static GridPane grid = new GridPane();
	 Map<Button, Pair<Integer,Integer>> button = new HashMap<>();
	 Map<Pair<Integer,Integer>, Button> coordinateMap = new HashMap<>();
	 //List<Piece> listOfPiece = new ArrayList<>();
	 DropShadow shadow = new DropShadow();
	 //Piece piece;
	// Pair<Integer,Integer> pair = null;
	 public Pair<Integer,Integer> stored = null;
	 
	@Override
	public void start(Stage primaryStage) throws Exception {
		
		this.stage = primaryStage;
		scene = new Scene(border, 700, 700);
		grid.setPrefSize(500, 500);
		grid.setAlignment(Pos.CENTER);
		//this.makePiece();
		//pair = new Pair<> (5,12);
		for(int column = HEIGHT_SIZE-1; column >= 0 ; column--){
			for(int row = 0; row < WIDTH_SIZE ; row++){
				Pair<Integer, Integer> pair = new Pair<> (row,column);
				Button b = new Button();
				if((row+column) % 2 == 0){
					b.setBackground(new Background(new BackgroundFill(Color.BEIGE, CornerRadii.EMPTY, Insets.EMPTY)));
				}else {
					b.setBackground(new Background(new BackgroundFill(Color.SADDLEBROWN, CornerRadii.EMPTY, Insets.EMPTY)));
				}
				
				b.setPrefSize(grid.getPrefWidth()/WIDTH_SIZE, grid.getPrefHeight()/HEIGHT_SIZE );
				button.put(b, pair);
				this.coordinateMap.put(pair, b);				
				
				b.addEventHandler(MouseEvent.MOUSE_ENTERED, new EventHandler<MouseEvent> () {
					@Override
					public void handle(MouseEvent event) {
						
						b.setEffect(shadow);
					}
				});
				
				b.addEventHandler(MouseEvent.MOUSE_EXITED, new EventHandler<MouseEvent> () {
					@Override
					public void handle(MouseEvent event) {
						b.setEffect(null);
					}
				});				
			 grid.add(b,row, HEIGHT_SIZE -column);
			}
			
		}
		this.SetPawns();
		/* MENU' A TENDINA IN ALTO*/
	 	Menu helpMenu = new Menu("Help");
		helpMenu.getItems().add(new MenuItem("Show Rules..."));
		helpMenu.getItems().add(new MenuItem("Show allowed moves..."));
		
		Menu editMenu = new Menu("Edit");
		editMenu.getItems().add(new MenuItem("No sounds..."));
		editMenu.getItems().add(new MenuItem("Leave the game"));
		MenuItem setting = new MenuItem("Show setting menu...");
		editMenu.getItems().add(setting);
		
		Menu newMenu = new Menu("New");
		newMenu.getItems().add(new MenuItem("New game"));
		newMenu.getItems().add(new MenuItem("Switch player..."));
		
		/* add all to a MenuBar*/
		MenuBar menuBar = new MenuBar();
		menuBar.getMenus().addAll(newMenu,editMenu,helpMenu);
		
		
		pane.getChildren().addAll(grid);
		GridPane.setConstraints(grid, 0, 0);
		
		border.setTop(menuBar);
		border.setCenter(pane);
		stage.setScene(scene);
		scene.getStylesheets().addAll(BoardLayout.class.getResource("board.css").toExternalForm());
		stage.setResizable(false);
		stage.show();
	}
	
	public void setPawnsIntoChessBoard(Map<Players, List<Pawn>> map){
		this.repaintTable();
		for(Players p : map.keySet()){
			for(Pawn pw : map.get(p)){
				// this.coordinate.get(pw.getActualPosition()).setIcon(pw.getImage());
			}
		}
	}
	
	public void SetPawns(){
		List<Pawn>  list = ControllerImp.getLog().getPawnList();
		for(Pawn p : list) {
			String s = p.getPlayer().equals(Players.playerWhite) ? "w_"+p.getType()+".png" : "b_"+p.getType()+".png"; 
			//ImageView iv = new ImageView(new Image(Scacchiera.class.getResource(("/pedine/"+s+".png")).toExternalForm()));
			//System.out.println("/images/pedine/"+s+".png");
			String path = "/pedine/"+s;
			ImageView iv = new ImageView(new Image(Scacchiera.class.getResource(path).toExternalForm()));
			iv.setFitWidth(DIMENSION);
			iv.setFitHeight(DIMENSION);
			this.coordinateMap.get(p.getActualPosition()).setGraphic(iv);
			
		}
	}
	
	/*public void MovePawns(Pair<Integer,Integer> pair){
		
		
	}*/
	

	/* method who shows all the threatened pawns*/
	public void showThreatenedPawns(){
		for(Pair<Integer,Integer> pair : C.getThreatenedPawns()){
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
		for(int column = HEIGHT_SIZE-1; column >= 0 ; column--){
			for(int row = 0; row < WIDTH_SIZE ; row++){
				Pair<Integer, Integer> pair = new Pair<> (row,column);
				Button b = new Button();
				if((row+column) % 2 == 0){
					b.setBackground(new Background(new BackgroundFill(Color.BEIGE, CornerRadii.EMPTY, Insets.EMPTY)));
				}else {
					b.setBackground(new Background(new BackgroundFill(Color.SADDLEBROWN, CornerRadii.EMPTY, Insets.EMPTY)));
				}
				
				b.setPrefSize(grid.getPrefWidth()/WIDTH_SIZE, grid.getPrefHeight()/HEIGHT_SIZE );
		
			}
		}
	}
	public static Scacchiera getLog(){
		return SCACCHIERA;
	}
	/*
	 * main method
	 * @return : void
	 */
	public static void main(final String[] args) {
	        launch(args);
    }
	    
}
