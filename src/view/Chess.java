package view;
import java.util.HashMap;
import java.util.Map;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.util.Pair;
import utilitiesView.Utilities;

public class Chess  {
	

	public Node display(String title) throws Exception {
		
		//Stage stage = new Stage();
		Scene scene;
		Map<Button,Pair<Integer,Integer>> button = new HashMap<>();
		StackPane s = new StackPane();
		GridPane g= new GridPane();
		DropShadow shadow = new DropShadow();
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
				b.setPrefSize(Utilities.WIDTH_TILE, Utilities.HEIGHT_TILE);
				g.add(b, (int) (Utilities.NUMBER_OF_TILE - column), row);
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
		scene.getStylesheets().addAll(BoardLayout.class.getResource("Board.css").toExternalForm());
		//stage.setScene(scene);
		//stage.show();
		return g;
	}
	
	//public static void main (String[] args) {launch(args);}

}
