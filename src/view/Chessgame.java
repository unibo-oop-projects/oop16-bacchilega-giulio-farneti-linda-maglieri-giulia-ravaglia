package view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Chessgame extends Application {
	private static final int SIZE = 8;
	Stage stage;
	BorderPane root = new BorderPane();
	// quello della scacchiera
	GridPane board = new GridPane();
	/* pannello semplice posto al centro del border layout a cui aggiungo la scacchiera*/
	StackPane pane = new StackPane();
	Scene scene;
	VBox numbers1 = new VBox(53);
	HBox letters1 = new HBox(65);
	 

	@Override
	public void start(Stage primaryStage) throws Exception {
		
			this.stage = primaryStage;
			scene = new Scene(root, 750, 700);
			
			 
		
			/* MENU' A TENDINA IN ALTO*/
		 	Menu helpMenu = new Menu("Help");
			helpMenu.getItems().add(new MenuItem("Show Rules..."));
			helpMenu.getItems().add(new MenuItem("Show allowed moves..."));
			
			Menu editMenu = new Menu("Edit");
			editMenu.getItems().add(new MenuItem("No sounds..."));
			editMenu.getItems().add(new MenuItem("Leave the game"));
			editMenu.getItems().add(new MenuItem("Show killed pawns..."));
			editMenu.getItems().add(new MenuItem("Show timer"));
			
			Menu newMenu = new Menu("New");
			newMenu.getItems().add(new MenuItem("New game"));
			newMenu.getItems().add(new MenuItem("Switch player..."));
			
			/* add all to a MenuBar*/
			MenuBar menuBar = new MenuBar();
			menuBar.getMenus().addAll(newMenu,editMenu,helpMenu);
			
			
			/*PANNELLO CENTRALE CON LA SCACCHIERA*/
			   for (int row = 0; row < SIZE; row++) {
		            for (int col = 0; col < SIZE; col++) {
		               Rectangle square = new Rectangle();
		               
		                if ((row + col) % 2 == 0) {
		                	square.setFill(Color.WHITE);
		                }else{
		                	square.setFill(Color.BLACK);
		                }
		                
		                board.add(square, col, row);
		                /* for a resizable chessboard -> cioè se cambio le dimensioni va sempre bene*/
		                square.widthProperty().bind(board.widthProperty().divide(SIZE));
		                square.heightProperty().bind(board.heightProperty().divide(SIZE));
		            }
		        }
		        
		        GridPane.setConstraints(board, 0, 0);
		        
		        Label label1 = new Label("1");
		        Label label2 = new Label("2");
		        Label label3 = new Label("3");
		        Label label4 = new Label("4");
		        Label label5 = new Label("5");
		        Label label6 = new Label("6");
		        Label label7 = new Label("7");
		        Label label8 = new Label("8");
		        
		        Label labelA = new Label("A");
		        Label labelB = new Label("B");
		        Label labelC = new Label("C");
		        Label labelD = new Label("D");
		        Label labelE = new Label("E");
		        Label labelF = new Label("F");
		        Label labelG = new Label("G");
		        Label labelH = new Label("H");
		        
		        numbers1.setPadding(new Insets(100, 80, 70, 70));
		        letters1.setPadding(new Insets(25 , 25, 20, 135));
		        numbers1.getChildren().addAll(label1, label2, label3, label4, label5, label6, label7, label8);
		        letters1.getChildren().addAll(labelA, labelB, labelC, labelD, labelE, labelF, labelG, labelH);
		      
		      
		        pane.getChildren().addAll(board, numbers1, letters1);
		        board.setMaxSize(600, 600);
		      
		        /*scene.getStylesheets().add
		        (ChessBox3D.class.getResource("application.css").toExternalForm());*/
		        root.setId("color-stack");
		       
			
		 
			root.setTop(menuBar);
			root.setCenter(pane);
			stage.setResizable(false);
			stage.setScene(scene);
			stage.show();
		
		
	}
	
	
	 public static void main(String[] args) {
	        launch(args);
	    }


}
