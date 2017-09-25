package view.RulesBook;

import java.net.URL;
import java.util.ResourceBundle;

import controller.RulesBook.BookControl;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

/**
 * Class that implements functions of rule book's base
 * 
 * Author: Linda Farneti.
 *
 */
public class RulesBookController {

    private Stage primaryStage;

    @FXML // ResourceBundle that was given to the FXMLLoader
    private ResourceBundle resources;

    @FXML // URL location of the FXML file that was given to the FXMLLoader
    private URL location;

    @FXML // fx:id="previousPage"
    private Button previousPage; // Value injected by FXMLLoader

    @FXML // fx:id="nextPage"
    private Button nextPage; // Value injected by FXMLLoader

    @FXML // fx:id="returnIndex"
    private Button returnIndex; // Value injected by FXMLLoader

    @FXML // fx:id="returnGame"
    private Button returnGame; // Value injected by FXMLLoader

    @FXML // This method is called by the FXMLLoader when initialization is complete
    private void initialize() {
        assert previousPage != null : "fx:id=\"previousPage\" was not injected: check your FXML file 'RulesBook.fxml'.";
        assert nextPage != null : "fx:id=\"nextPage\" was not injected: check your FXML file 'RulesBook.fxml'."; 
        assert returnIndex != null : "fx:id=\"returnIndex\" was not injected: check your FXML file 'RulesBook.fxml'.";
        assert returnGame != null : "fx:id=\"returnGame\" was not injected: check your FXML file 'RulesBook.fxml'."; 
    }

    @FXML
    private void doButtonNext(final ActionEvent event) {
        BookControl.getLog().nextPage();
    }

    @FXML
    private void doButtonPrevious(final ActionEvent event) {
        BookControl.getLog().previousPage();
    }

    @FXML 
    private void openGame(final ActionEvent event) {
        RulesBookLoading.getLog().getPrimaryStage().close();
        this.primaryStage.close();
    }

    @FXML 
    private void openIndex(final ActionEvent event) {
        BookControl.getLog().setPage(0);
    }

}

