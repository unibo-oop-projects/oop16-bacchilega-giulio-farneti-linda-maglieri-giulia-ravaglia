package view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import view.Menu.MainMenu;
import view.Popup.ConfirmBox;
import view.Utilities.Utilities;
/**
 * 
 * Author: Giulia Maglieri.
 *
 */
public final class ConfirmBox1 {
    /**
     * 
     */
      private ConfirmBox1() { }
    private static boolean answer;
    /**
     * 
     * @param title String
     * @param message String
     * @return boolean
     */
    public static boolean display(final String title, final String message) {
        Stage window = new Stage();
            window.initModality(Modality.APPLICATION_MODAL);
            VBox layout = new VBox(10);
            MainMenu main = new MainMenu();
            Scene scene = new Scene(layout, Utilities.POPUP_WIDTH, Utilities.POPUP_HEIGHT);
            window.setTitle(title);
            Button y = new Button("yes");
            y.setPrefSize(Utilities.BTN_WIDTH, Utilities.BTN_HEIGHT);
            Button n = new Button("no");
            n.setPrefSize(Utilities.BTN_WIDTH, Utilities.BTN_HEIGHT);
            Label label = new Label();
            label.setText(message);
            layout.setAlignment(Pos.CENTER);
            layout.getChildren().addAll(label, y, n);
            y.setOnAction(e -> {
                answer = true;
                    window.close();
                    closeBoardLayout();
                    main.start(new Stage());
                    BoardLayout.getLog().getStage().setOnCloseRequest(e1 -> {
                    e1.consume();
                    closeBoardLayout();
                    BoardLayout.getLog().getStage().close();
                    });
            });
            n.setOnAction(e -> {
                answer = false;
                    window.close();
            });
            window.setScene(scene);
            scene.getStylesheets().addAll(ConfirmBox.class.getResource("confirm.css").toExternalForm());
            window.initModality(Modality.APPLICATION_MODAL);
            window.initStyle(StageStyle.UNDECORATED);
            window.showAndWait();
            return answer;
    }
    /**
     *  private method for closing the application.
     */
    private static void closeBoardLayout() {
        if (answer) {
            BoardLayout.getLog().getStage().close();
            }
    }
}
