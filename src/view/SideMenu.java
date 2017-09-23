package view;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import controller.ControllerImp;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import utilitiesView.ScreenDimension.ScreenDim;
import utilitiesView.Utilities;
import view.RulesBook.RulesBookLoading;

public class SideMenu {
	List<Button> buttons;
	ImageView iv ;
	Scene scene;
	/* create object RulesBook*/
	RulesBookLoading rules = new RulesBookLoading();
	/* create object MainMenu*/
	MainMenu main = new MainMenu();
OptionsGame options = new OptionsGame();
	
	
	public Node display(String title) {
		
		VBox sideMenu = new VBox();
		sideMenu.setPrefWidth(Utilities.VBOX_WIDTH);
		sideMenu.setId("vertical-menu");
		buttons = new ArrayList<>();
		for(int i = 0 ; i < 6 ; i++){
			Button btn = new Button();
			buttons.add(btn);
			btn.setPrefSize(Utilities.BTN_WIDTH, Utilities.BTN_HEIGHT);
			btn.setId("button");
			 iv = new ImageView(new Image(SideMenu.class.getResource("/image/"+String.valueOf(i)+".png").toExternalForm()));
			this.buttons.get(i).setGraphic(iv);
			sideMenu.getChildren().add(btn);
			btn.setOnAction(e -> this.actionPerformed(e));
			this.menuDecorator(btn);
		}
	
		sideMenu.setAlignment(Pos.CENTER);
		scene = new Scene(sideMenu, Utilities.VBOX_WIDTH, ScreenDim.getHeight());
		scene.getStylesheets().addAll(this.getClass().getResource( "blackBoard.css").toExternalForm());
		return sideMenu;
	}
	
	public void actionPerformed(ActionEvent e){
		int idx = buttons.indexOf(e.getSource());
		switch(idx) {
		case 0: System.out.println("Gestisci suoni");
		break;
		case 1 :  main.start(new Stage()); 
		break;
		case 2 : options.start(new Stage());
		break;
		case 3 :  RulesBookLoading.getLog().start(new Stage());
		break;
		case 4 : ControllerImp.getLog().undoMove();
		break;
		case 5 :  ConfirmBox.display("Confirm", "Are you sure you want to close the application?");
		break ;
		default : break;
		}
}
	public void menuDecorator(Button btn){
	btn.setOnMouseEntered(e -> { btn.setId("button-listener");});
	btn.setOnMouseExited( e -> { btn.setId("button");});}

}
