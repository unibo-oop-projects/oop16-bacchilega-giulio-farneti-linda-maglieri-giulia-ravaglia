package view;
	
import java.net.URL;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.fxml.FXMLLoader;

public class RulesBook extends Application {
	public AnchorPane root;
	public Scene scene;
	public Stage stage;
	
	
	private static RulesBook RULESBOOK;

	public void start(Stage primaryStage) {
		//this.stage = primaryStage;
		try {
			stage = primaryStage;
			System.out.println(this.getClass().getClassLoader().getResource("Index.fxml"));
           String s = this.getClass().getClassLoader().getResource("Index.fxml").toString();
			//root = FXMLLoader.Load(s);
			scene = new Scene(root);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			stage.setScene(scene);
			stage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static RulesBook getLog() {
		if (RULESBOOK == null) {
			RULESBOOK = new RulesBook();
		}
		return RULESBOOK;
	}
	
	/*public static void show() {
		AnchorPane root;
		Scene scene;
		Stage stage = new Stage();
		try {
            root = FXMLLoader.load(RulesBook.class.getClassLoader().getResource("Index.fxml"));			
			scene = new Scene(root);
			scene.getStylesheets().add(RulesBook.class.getResource("application.css").toExternalForm());
			stage.setScene(scene);
			stage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}*/
	
	public static void main(String[] args) {
		launch(args);
	}
	
	 public void openCapter(int capter) {
	    	String capterName = "";
	    	switch (capter) {
		    	case 1:
		    		capterName = "Index";
		    		break;
		    	case 2:
		    		capterName = "Capter1";
		    		break;
		    	case 3:
		    		capterName = "Capter2";
		    		break;
		    	case 4: 
		    		capterName = "Capter2_1";
		    		break;
		    	case 5:
		    		capterName = "Capter2_2";
		    		break;
		    	case 6:
		    		capterName = "Capter2_3";
		    		break;
		    	case 7:
		    		capterName = "Capter2_4";
		    		break;
		    	case 8:
		    		capterName = "Capter2_5";
		    		break;
		    	case 9:
		    		capterName = "Capter2_6";
		    		break;
		    	case 10:
		    		capterName = "Capter3";
		    		break;
		    	case 11:
		    		capterName = "Capter3_1";
		    		break;
		    	case 12:
		    		capterName = "Capter3_2";
		    		break;
		    	case 13:
		    		capterName = "Capter4";
		    		break;
		    	case 14:
		    		capterName = "Capter5";
		    		break;
		    	case 15:
		    		capterName = "Capter5_2";
		    		break;
		    	case 16:
		    		capterName = "Capter6_2";
		    		break;
		    	case 17: 
		    		capterName = "Capter6_3";
		    		break;
	    	}
	    	
	    	try {
	    		RulesBook.getLog().root = (AnchorPane)FXMLLoader.load(getClass().getResource("/Capters/" + capterName + ".fxml"));
	    	    RulesBook.getLog().scene = new Scene(RulesBook.getLog().root);
	    	    Stage primaryStage = new Stage();
	    	    primaryStage.setScene(RulesBook.getLog().scene);
	    	    primaryStage.show();
	    	    
	    	} catch (Exception e) {
	    		e.printStackTrace();
	    	}
	    	
	    }
	
	

}
