package view;

import controller.ControllerImp;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import utilitiesView.Utilities;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;

/**
 * Class that shows the various game options.
 * 
 * Author: Linda Farneti
 *
 */
public class OptionsGame extends Application {

    private Stage stage;
    private GridPane gridBase;
    private GridPane gridOptions;
    private Text scenetitle;
    private Label lMoves;
    private Label lThreat;
    private Label lSounds;
    private CheckBox cbMoves;
    private CheckBox cbThreat;
    private CheckBox cbSounds;
    private Button home;

    @Override
    public void start(final Stage primaryStage) {
        stage = primaryStage;
        stage.setTitle("CheckMate!");
        stage.initStyle(StageStyle.UNDECORATED);
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/Menu/chessIcon.png")));
        stage.setResizable(false);

        gridBase = new GridPane();
        gridBase.setId("game-root");
        gridOptions = new GridPane();

        gridBase.add(gridOptions, 0, 1);

        gridBase.setAlignment(Pos.CENTER);
        gridBase.setHgap(3);
        gridBase.setVgap(2);

        scenetitle = new Text("Options\n");
        scenetitle.setId("title-text");
        gridBase.add(scenetitle, 0, 0);

        gridOptions.setAlignment(Pos.TOP_LEFT);
        gridOptions.setHgap(3);
        gridOptions.setVgap(2);

        lMoves = new Label("Possible moves: ");
        gridOptions.add(lMoves, 0, 1);
        cbMoves = new CheckBox();
        cbMoves.setSelected(ControllerImp.getLog().getMoves());
        gridOptions.add(cbMoves, 1, 1);

        lThreat = new Label("Threatened pawns: ");
        gridOptions.add(lThreat, 0, 2);
        cbThreat = new CheckBox();
        cbThreat.setSelected(ControllerImp.getLog().getThreat());
        gridOptions.add(cbThreat, 1, 2);

        lSounds = new Label("Sounds: ");
        gridOptions.add(lSounds, 0, 3);
        cbSounds = new CheckBox();
        cbSounds.setSelected(ControllerImp.getLog().getSound());
        gridOptions.add(cbSounds, 1, 3);

        home = new Button("Back to the game");
        gridBase.add(home, 2, 2);

        home.setOnAction(e -> this.actionPerformed(e));

        Scene scene = new Scene(gridBase, Utilities.WIDTH_MENU, Utilities.HEIGHT_MENU);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(scene);

        scene.getStylesheets().add(MainMenu.class.getResource("InitialMenu.css").toExternalForm());
        primaryStage.show();
    }

    /**
     * 
     * @param e
     */
    public void actionPerformed(final ActionEvent e) {
        if ((cbMoves.isSelected() && !ControllerImp.getLog().getMoves()) || (!cbMoves.isSelected() && ControllerImp.getLog().getMoves())) {
            ControllerImp.getLog().movesCheck();
        }
        if ((cbThreat.isSelected() && !ControllerImp.getLog().getThreat()) || (!cbThreat.isSelected() && ControllerImp.getLog().getThreat())) {
            ControllerImp.getLog().threatCheck();
        }
        if ((cbSounds.isSelected() && !ControllerImp.getLog().getSound()) || (!cbSounds.isSelected() && ControllerImp.getLog().getSound())) {
            ControllerImp.getLog().soundsCheck();
        }
        stage.close();
    }

    /**
     * Method that return the primaryStage.
     * 
     * @return stage
     */
    public Stage getPrimaryStage() {
        return stage;
    }
}
