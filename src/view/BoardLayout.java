package view;

import java.util.HashMap;
import java.util.Map;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Pair;

public class BoardLayout extends Application {
	
	private final static int WIDTH_TILE = 8;
	private final static int HEIGHT_TILE = 8;
	
	Stage stage;
	Scene scene;
	BorderPane b = new BorderPane();
	GridPane g = new GridPane();
	HBox removedPiece = new HBox();
	DropShadow shadow = new DropShadow();
	/* side Menu*/
	VBox sideMenu = new VBox();
	/* top box*/
	HBox topHbox = new HBox();
	
	
	Map<Button,Pair<Integer,Integer>> button = new HashMap<>();
	public void start(Stage stage) throws Exception {
		
		this.stage = stage;
		stage.setTitle("CHESSBOARD");
		g.setPrefSize(500, 500);
		

		
		for(int column = HEIGHT_TILE-1 ; column >= 0 ; column--){
			for(int row = 0 ; row < WIDTH_TILE ; row++){
				Button b = new Button();
				if((row+column) % 2 == 0){
					b.setBackground(new Background(new BackgroundFill(Color.valueOf("#FFFFCC"), CornerRadii.EMPTY, Insets.EMPTY)));
				} else {
					b.setBackground(new Background(new BackgroundFill(Color.valueOf("#663300"), CornerRadii.EMPTY, Insets.EMPTY)));
				}
				Pair<Integer,Integer> p = new Pair<Integer,Integer>(row,column);
				button.put(b, p);
				b.setPrefSize(g.getPrefWidth()/WIDTH_TILE, g.getPrefHeight()/HEIGHT_TILE);
				g.add(b, HEIGHT_TILE-column, row);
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
				
			}
		}
		
		removedPiece.setPrefHeight(70);
		//removedPiece.setStyle("-fx-background-color : #FFFFCC");
		//removedPiece.setId("hbox-border");
		
		/* icone presenti nei bottoni*/
		/*Image image0 = new Image(BoardLayout.class.getResource("/icons/0.png").toExternalForm());
		ImageView iv0 = new ImageView(image0);
		Image image1 = new Image(BoardLayout.class.getResource("/icons/1.png").toExternalForm());
		ImageView iv1 = new ImageView(image1);
		Image image2 = new Image(BoardLayout.class.getResource("/icons/2.png").toExternalForm());
		ImageView iv2 = new ImageView(image2);
		Image image3 = new Image(BoardLayout.class.getResource("/icons/3.png").toExternalForm());
		ImageView iv3 = new ImageView(image3);
		Image image4 = new Image(BoardLayout.class.getResource("/icons/4.png").toExternalForm());
		ImageView iv4 = new ImageView(image4);
		Image image5 = new Image(BoardLayout.class.getResource("/icons/5.png").toExternalForm());
		ImageView iv5 = new ImageView(image5);*/
		
		/*gif*/
		/*Image gif = new Image(BoardLayout.class.getResource("/icons/cl2.gif").toExternalForm());
		ImageView gifView = new ImageView(gif);
		Label gifLabel = new Label();
		gifLabel.setGraphic(gifView);*/
		
		Label timerLabel = new Label("Time to Play:");
		
		topHbox.setPrefHeight(70);
		
		topHbox.getChildren().addAll(/*gifLabel,*/timerLabel);
		
		
		
		
		/* pane */
		Pane pane0 = new Pane();
		Pane pane1 = new Pane();
		Pane pane2 = new Pane();
		Pane pane3 = new Pane();
		Pane pane4 = new Pane();
		Pane pane5 = new Pane();
		pane0.setPrefSize(5, 50);
		pane0.setStyle("-fx-background-color : #CC6600");
		pane1.setPrefSize(5, 50);
		pane1.setStyle("-fx-background-color : #CC6600");
		pane2.setPrefSize(5, 50);
		pane2.setStyle("-fx-background-color : #CC6600");
		pane3.setPrefSize(5, 50);
		pane3.setStyle("-fx-background-color : #CC6600");
		pane4.setPrefSize(5, 50);
		pane4.setStyle("-fx-background-color : #CC6600");
		pane5.setPrefSize(5, 50);
		pane5.setStyle("-fx-background-color : #CC6600");
		
		/* bottoni*/
		Button btn0 = new Button();
		//btn0.setGraphic(iv0);
		btn0.setPrefSize(45, 50);
		btn0.setStyle("-fx-background-color : #CC6600");
		menuDecorator(btn0, pane0);
		btn0.setOnAction(e -> {System.out.println("Show Timer...");});
		Button btn1 = new Button();
		//btn1.setGraphic(iv1);
		btn1.setPrefSize(45, 50);
		btn1.setStyle("-fx-background-color : #CC6600");
		menuDecorator(btn1, pane1);
		btn1.setOnAction(e -> {System.out.println("Sound...");});
		Button btn2 = new Button();
		//btn2.setGraphic(iv2);
		btn2.setPrefSize(45, 50);
		btn2.setStyle("-fx-background-color : #CC6600");
		menuDecorator(btn2, pane2);
		btn2.setOnAction(e -> {System.out.println("No Sound...");});
		Button btn3 = new Button();
		//btn3.setGraphic(iv3);
		btn3.setPrefSize(45, 50);
		btn3.setStyle("-fx-background-color : #CC6600");
		menuDecorator(btn3, pane3);
		btn3.setOnAction(e -> {System.out.println("Pause...");});
		Button btn4 = new Button();
		//btn4.setGraphic(iv4);
		btn4.setPrefSize(45, 50);
		btn4.setStyle("-fx-background-color : #CC6600");
		menuDecorator(btn4, pane4);
		btn4.setOnAction(e -> {System.out.println("Settings...");});
		Button btn5 = new Button();
		//btn5.setGraphic(iv5);
		btn5.setPrefSize(45, 50);
		btn5.setStyle("-fx-background-color : #CC6600");
		menuDecorator(btn5, pane5);
		btn5.setOnAction(e -> {System.out.println("Help...");});
		
		/* hbox items*/
		HBox hbox0 = new HBox();
		hbox0.getChildren().addAll(btn0, pane0);
		HBox hbox1 = new HBox();
		hbox1.getChildren().addAll(btn1, pane1);
		HBox hbox2 = new HBox();
		hbox2.getChildren().addAll(btn2, pane2);
		HBox hbox3 = new HBox();
		hbox3.getChildren().addAll(btn3, pane3);
		HBox hbox4 = new HBox();
		hbox4.getChildren().addAll(btn4, pane4);
		HBox hbox5 = new HBox();
		hbox5.getChildren().addAll(btn5, pane5);
		
		
		/* side menu*/
		sideMenu.setPrefWidth(50);
		sideMenu.setStyle("-fx-background-color : #CC6600");
		sideMenu.getChildren().addAll(hbox0,hbox1, hbox2, hbox3, hbox4, hbox5);
		
		/*Image image = new Image("background.jpg");
		ImageView iw = new ImageView(image);
		iw.setFitWidth(680);
		iw.setId("img");
		b.getChildren().add(iw);*/
		
		g.setAlignment(Pos.CENTER);
		b.setCenter(g);
		b.setRight(sideMenu);
		b.setBottom(removedPiece);
		b.setTop(topHbox);
		b.setStyle("-fx-background-color : #FFCC99");
		
		scene = new Scene(b, 650, 650);
		//scene.getStylesheets().addAll(BoardLayout.class.getResource("app.css").toExternalForm());
		stage.setScene(scene);
		stage.setResizable(false);
		stage.show();
		
	}
	
	
	
	public void menuDecorator(Button btn, Pane pane){
		btn.setOnMouseEntered(e -> {
			btn.setStyle("-fx-background-color : #663300");
			pane.setStyle("-fx-background-color : #FFFFFF");
		});
		btn.setOnMouseExited( e -> {
			
			btn.setStyle("-fx-background-color : #CC6600");
			pane.setStyle("-fx-background-color : #CC6600");
			
		});
		
	}
	
	public static void main(String[] args){
		launch(args);
	}

}
