package view;

import java.net.URL;
import java.util.ResourceBundle;

import controller.BookControl;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import controller.BookControl;

public class RulesBookAction {
	
	Stage primaryStage;

    @FXML // ResourceBundle that was given to the FXMLLoader
    private ResourceBundle resources;

    @FXML // URL location of the FXML file that was given to the FXMLLoader
    private URL location;

    @FXML // fx:id="previousPage"
    private Button previousPage; // Value injected by FXMLLoader
    
    @FXML // fx:id="nextPage"
    private Button nextPage; // Value injected by FXMLLoader
    
    @FXML // This method is called by the FXMLLoader when initialization is complete
    void initialize() {
        assert previousPage != null : "fx:id=\"previousPage\" was not injected: check your FXML file 'RulesBook.fxml'.";
        assert nextPage != null : "fx:id=\"nextPage\" was not injected: check your FXML file 'RulesBook.fxml'."; 
    }
    
    @FXML
    void doButtonNext(ActionEvent event) {
    	System.out.println("Next page");
    	BookControl.getLog().nextPage();	
    }
    
    @FXML
    void doButtonPrevious(ActionEvent event) {
    	System.out.println("Previous page");
        BookControl.getLog().previousPage();
    }
    
}
