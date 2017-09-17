/**
 * Sample Skeleton for 'RulesBook.fxml' Controller Class
 */

package view;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;

public class IndexController {

    @FXML // ResourceBundle that was given to the FXMLLoader
    private ResourceBundle resources;

    @FXML // URL location of the FXML file that was given to the FXMLLoader
    private URL location;
    
    @FXML // fx:id="bCap1"
    private Button bCap1; // Value injected by FXMLLoader
    
    @FXML // fx:id="bCap2"
    private Button bCap2; // Value injected by FXMLLoader
    
    @FXML // fx:id="bCap3"
    private Button bCap3; // Value injected by FXMLLoader
    
    @FXML // fx:id="bCap4"
    private Button bCap4; // Value injected by FXMLLoader
    
    @FXML // fx:id="bCap5"
    private Button bCap5; // Value injected by FXMLLoader
    
    @FXML // fx:id="bCap6"
    private Button bCap6; // Value injected by FXMLLoader

    @FXML // This method is called by the FXMLLoader when initialization is complete
    void initialize() {
        
        assert bCap1 != null : "fx:id=\"bCap1\" was not injected: check your FXML file 'Index.fxml'.";
        assert bCap2 != null : "fx:id=\"bCap2\" was not injected: check your FXML file 'Index.fxml'.";
        assert bCap3 != null : "fx:id=\"bCap3\" was not injected: check your FXML file 'Index.fxml'.";
        assert bCap4 != null : "fx:id=\"bCap4\" was not injected: check your FXML file 'Index.fxml'.";
        assert bCap5 != null : "fx:id=\"bCap5\" was not injected: check your FXML file 'Index.fxml'.";
        assert bCap6 != null : "fx:id=\"bCap6\" was not injected: check your FXML file 'Index.fxml'.";
       
    }

    
    @FXML
    void goCapter1 (ActionEvent event) {
    	System.out.println("Go capter 1");
    }


	@FXML
    void goCapter2 (ActionEvent event) {
    	System.out.println("Go capter 2");
    }
    
    @FXML
    void goCapter3 (ActionEvent event) {
    	System.out.println("Go capter 3");
    }
    
    @FXML
    void goCapter4 (ActionEvent event) {
    	System.out.println("Go capter 4");
    }
    
    @FXML
    void goCapter5 (ActionEvent event) {
    	System.out.println("Go capter 5");
    }
    
    @FXML
    void goCapter6 (ActionEvent event) {
    	System.out.println("Go capter 6");
    }
}
