package view;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class LoadingRuleBase extends Application {

    private Stage primaryStage;
    private AnchorPane rootLayout;
    private static final LoadingRuleBase LOAD_RULEBASE = new LoadingRuleBase();

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        String s = "Capter6_2.fxml";
        initRootLayout(s);

    }

    /**
     * Initializes the root layout.
     */
    public void initRootLayout(String s) {
        try {
            // Load root layout from fxml file.
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(LoadingRuleBase.class.getResource(s));
            rootLayout = (AnchorPane) loader.load();

            // Show the scene containing the root layout.
            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Returns the main stage.
     * @return
     */
    public Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void main(String[] args) {
        launch(args);
    }
    
    public void openCapter(int capter){
    	String capterName;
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
	    		capterName = "Capter3_3";
	    		break;
	    	case 14:
	    		capterName = "Capter4";
	    		break;
	    	case 15:
	    		capterName = "Capter5";
	    		break;
	    	case 16:
	    		capterName = "Capter5_2";
	    		break;
	    	case 17: 
	    		capterName = "Capter6_2";
	    		break;
	    	case 18:
	    		capterName = "Capter6_3";
	    		break;
	    	default:
	    		capterName = "";
    	}
    	
    	//initRootLayout(capterName + ".fxml");
    	System.out.println(capterName);
    	
    }
    
    public static LoadingRuleBase getLog() {
    	return LOAD_RULEBASE;
    }
    
}