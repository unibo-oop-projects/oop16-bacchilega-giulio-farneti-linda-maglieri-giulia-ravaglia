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

    //private List<Label> labelList = new ArrayList<>();
    //private List<CheckBox> checkBoxes = new ArrayList<>();

    public OptionsGame() {
        gridBase = new GridPane();
        gridOptions = new GridPane();
    }

    @Override
    public void start(final Stage primaryStage) {
        stage = primaryStage;
        stage.setTitle("CheckMate!");
        stage.initStyle(StageStyle.UNDECORATED);
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/Menu/chessIcon.png")));
        stage.setResizable(false);

        gridBase.setId("game-root");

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

        /*for (int i = 0; i < 3; i++) {
            Label label = new Label();
            labelList.add(label);
            CheckBox checkB = new CheckBox();
            checkBoxes.add(checkB);

            switch(i) {
            case 0:
                label.setText("Possible moves: ");
                checkB.setSelected(ControllerImp.getLog().getMoves());
                break;
            case 1:
                label.setText("Threatened pawns: ");
                checkB.setSelected(ControllerImp.getLog().getThreat());
                break;
            case 2:
                label.setText("Sounds: ");
                checkB.setSelected(ControllerImp.getLog().getSound());
                break;
            default:
            }
            gridOptions.add(label, 0, i + 1);
            gridOptions.add(checkB, 1, i + 1);
        }*/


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
     * Useful method for button's actionListener.
     * 
     * @param e event
     */
    public void actionPerformed(final ActionEvent e) {
       /* for (int i = 0; i < 3; i++) {
            switch(i) {
            case 0: 
                if ((checkBoxes.get(i).isSelected() && !ControllerImp.getLog().getMoves()) || (!checkBoxes.get(i).isSelected() && ControllerImp.getLog().getMoves())) {
                    ControllerImp.getLog().movesCheck();
                }
                break;
            case 1:
                if ((checkBoxes.get(i).isSelected() && !ControllerImp.getLog().getThreat()) || (!checkBoxes.get(i).isSelected() && ControllerImp.getLog().getThreat())) {
                    ControllerImp.getLog().threatCheck();
                }
                break;
            case 2:
                if ((checkBoxes.get(i).isSelected() && !ControllerImp.getLog().getSound()) || (!checkBoxes.get(i).isSelected() && ControllerImp.getLog().getSound())) {
                    ControllerImp.getLog().soundsCheck();
                }
                break;
            default:
            }
            stage.close();
        }

    */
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
