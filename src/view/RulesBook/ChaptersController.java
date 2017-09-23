package view.RulesBook;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class ChaptersController {
	
	 @FXML // ResourceBundle that was given to the FXMLLoader
	    private ResourceBundle resources;

	    @FXML // URL location of the FXML file that was given to the FXMLLoader
	    private URL location;
	    
	    List<Button> buttons = new ArrayList<>();

	    @FXML // This method is called by the FXMLLoader when initialization is complete
	    void initialize() {
	    	
		    for (int i = 0; i < 15; i++) {
		    	Button btn = new Button();
		    	buttons.add(btn);
		    	btn.setOnAction(new EventHandler<ActionEvent>() {

					@Override
					public void handle(ActionEvent event) {
						try {
							doSetPage(event);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
		    		
		    	});
		    }
	        
	        for (int i = 0; i < 15; i++) {
	        	assert "b"+i != null : "fx:id=\"b" + i + "\" was not injected check your FXML file 'Index.fxml'.";
	        }
	    }
	   
	    
	    @FXML   
	    void doSetPage(ActionEvent event) throws Exception {
	    	//RulesBook.getLog().openCapter(2);
	    	//BookControl.getLog().setPage();
	    	System.out.println("Bottone premuto");
	    	RulesBookLoading.getLog().openChapter(2);
	    	
	    }

	}

