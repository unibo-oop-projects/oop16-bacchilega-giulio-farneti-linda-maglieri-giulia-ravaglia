package view;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Pair;

public class Scacchiera extends Application {
	

	 private final static int WIDTH_SIZE = 8;
	 private final static int HEIGHT_SIZE = 8;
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
	 public Pair<Integer,Integer> stored = null;
	 
	 
	

	@Override
	public void start(Stage primaryStage) throws Exception {
		
		this.stage = primaryStage;
		scene = new Scene(border, 700, 700);
		grid.setPrefSize(500, 500);
		grid.setAlignment(Pos.CENTER);
		//this.makePiece();
		for(int column = HEIGHT_SIZE-1; column >= 0 ; column--){
			for(int row = 0; row < WIDTH_SIZE ; row++){
				Pair<Integer, Integer> pair = new Pair<> (row,column);
				Button b = new Button();
				if((row+column) % 2 == 0){
					b.setBackground(new Background(new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY)));
				}else {
					b.setBackground(new Background(new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY)));
				}
				
				b.setPrefSize(grid.getPrefWidth()/WIDTH_SIZE, grid.getPrefHeight()/HEIGHT_SIZE );
				button.put(b, pair);
				this.coordinateMap.put(pair, b);
				
				/* popolo la scacchiera con i pezzi*/
				/*if(column>= 0 && column < 2){
					piece = makePiece(PieceType.RED, row, column);
				}
				if(column >= 6 ){
					piece = makePiece(PieceType.BLUE, row, column);
				}
				
				b.setGraphic(piece);
				setPiece(piece);*/
				
				
				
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
				
				b.setOnAction(new EventHandler<ActionEvent>() {
					@Override
					public void handle(ActionEvent event) {
						Pair<Integer,Integer> hit = button.get((Button)event.getSource());
						
						if(Scacchiera.this.stored != null){
							//Scacchiera.this.setMove(Scacchiera.this.stored, hit);
							Scacchiera.this.stored = null;
						}else{
							Scacchiera.this.stored = hit;
							System.out.println(Scacchiera.this.stored);
						}
						
					}
					
				});
				
			 grid.add(b,row, HEIGHT_SIZE -column);
			
				
			}
			
			
		}
		//this.drawPiece();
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
		stage.setResizable(false);
		stage.show();
		
		
	}
	
	/*private List<Piece> makePiece (){
		for (int i = 0; i < 2; i++){
			for (int j = 0; j < WIDTH_SIZE; j++){
				Piece p = new Piece(PieceType.BLUE,j,i);
				this.listOfPiece.add(p);
			}
		}
		
		for (int i = WIDTH_SIZE-1; i >= WIDTH_SIZE-2; i--){
			for (int j = 0; j < WIDTH_SIZE; j++){
				Piece p = new Piece(PieceType.RED,j,i);
				this.listOfPiece.add(p);
			}
		}
		//Piece piece = new Piece(type, x, y);
		//System.out.println(this.listOfPiece);
		return this.listOfPiece;
	}
	
	public void setMove(Pair<Integer,Integer> first, Pair<Integer,Integer> next){
		for (Piece p : this.listOfPiece){
			if (p.getPosition().equals(first)){
				this.coordinateMap.get(first).setGraphic(null);
				p.setNewPosition(next);
			}
		}
		this.drawPiece();
	}
	public void drawPiece(){
		this.listOfPiece.stream().forEach(x-> this.coordinateMap.get(x.getPosition()).setGraphic(x));
	}
	public Piece getPiece(){
		return this.piece;
	}
	
	public void setPiece(Piece piece){
		this.piece = piece;
	}
	
	public boolean hasPiece(){
		return (!this.listOfPiece.isEmpty());
	}
	*/
	public static void main(String[] args) {
	        launch(args);
	    }
	

}
