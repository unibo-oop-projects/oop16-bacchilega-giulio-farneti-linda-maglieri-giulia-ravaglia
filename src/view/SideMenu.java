package view;

import java.util.ArrayList;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import utilitiesView.ScreenDimension.ScreenDim;
import utilitiesView.Utilities;

public class SideMenu {
	List<Button> buttons;
	ImageView iv ;
	Scene scene;
	/* create object OptionsMenu*/
	OptionsMenu options = new OptionsMenu();
	/* create object RulesBook*/
	RulesBook rules = new RulesBook();
	/* create object MainMenu*/
	MainMenu main = new MainMenu();
	
	public Node display(String title) {
		
		VBox sideMenu = new VBox();
		sideMenu.setPrefWidth(Utilities.VBOX_WIDTH);
		sideMenu.setStyle("-fx-background-color : #994C00");
		buttons = new ArrayList<>();
		for(int i = 0 ; i < 6 ; i++){
			Button btn = new Button();
			buttons.add(btn);
			btn.setPrefSize(Utilities.BTN_WIDTH, Utilities.BTN_HEIGHT);
			btn.setId("button");
			 iv = new ImageView(new Image(BoardLayout.class.getResource("/image/"+String.valueOf(i)+".png").toExternalForm()));
			this.buttons.get(i).setGraphic(iv);
			sideMenu.getChildren().add(btn);
			btn.setOnAction(e -> this.actionPerformed(e));
			this.menuDecorator(btn);
		}
	
	sideMenu.setAlignment(Pos.CENTER);
	scene = new Scene(sideMenu, Utilities.VBOX_WIDTH, ScreenDim.getHeight());
	scene.getStylesheets().addAll(SideMenu.class.getResource("brownBoard.css").toExternalForm());
	return sideMenu;
	}
	
	public void actionPerformed(ActionEvent e){
		int idx = buttons.indexOf(e.getSource());
		switch(idx) {
		case 0: System.out.println("Gestisci suoni");
		break;
		case 1 : { System.out.println("Gestisci i suoni..."); main.start(main.getPrimaryStage()); }
		break;
		case 2 : /*VictoryPanel.display("victory");*/
		break;
		case 3 : System.out.println("Disabilita il timer...");
		break;
		case 4 : {System.out.println("Vai al pannello impostazioni..."); options.start(options.getPrimaryStage());}
		break;
		case 5 : System.out.println("Guarda le regole principali..."); rules.start(rules.getPrimaryStage());
		break;
		case 6 : System.out.println("Torna indietro di una mossa...");
		break;
		case 7 : System.out.println("Avanza  di una mossa...");
		break;
		default : System.out.println("D");
		}
}
	public void menuDecorator(Button btn){
	btn.setOnMouseEntered(e -> { btn.setId("button-listener");});
	btn.setOnMouseExited( e -> { btn.setId("button");});}

}
