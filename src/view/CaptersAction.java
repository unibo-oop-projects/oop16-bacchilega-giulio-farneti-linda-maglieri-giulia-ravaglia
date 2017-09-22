package view;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class CaptersAction {
	
	@FXML // ResourceBundle that was given to the FXMLLoader
    private ResourceBundle resources;

    @FXML // URL location of the FXML file that was given to the FXMLLoader
    private URL location;
    
    @FXML
    List<Button> buttons = new ArrayList<>();

    @FXML // This method is called by the FXMLLoader when initialization is complete
    void initialize() {
    	for (int i = 0; i < 14; i++) {
    		int var = i;
    		Button btn = new Button();
    		buttons.add(btn);
    		btn.setOnAction(new EventHandler<ActionEvent>() {
    			@Override
    			public void handle(ActionEvent event) {
    				try {
    					System.out.println("Premuto bottone " + var);
    					doSetPage(event);
    					//BookControl.getLog().setPage(var)
    				} catch (Exception e) {
    					e.printStackTrace();
    				}
    			}
    		});
    	}
    	
    	 for (int i = 0; i < 14; i++) {
         	assert "btn"+i != null : "fx:id=\"btn" + i + "\" was not injected check your FXML file 'Index.fxml'.";
         }
    }
    
    @FXML 
    void doSetPage(ActionEvent event) throws Exception {
    	LoadingRuleBase.getLog().openCapter(2);
    }

}
