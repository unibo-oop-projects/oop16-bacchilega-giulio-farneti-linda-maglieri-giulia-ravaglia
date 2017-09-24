package view.RulesBook;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import utilitiesView.Utilities;

public class PageWarning {

    private static final PageWarning PAGEWARNING = new PageWarning();

    public static void display(String text) {

        Stage stage = new Stage();
        GridPane pane = new GridPane();
        Scene scene = new Scene(pane, Utilities.POPUP_WIDTH / 2, Utilities.POPUP_HEIGHT / 2);
        Label label = new Label(text);

        stage.initModality(Modality.APPLICATION_MODAL);
        stage.initStyle(StageStyle.UNDECORATED);

        pane.setVgap(1);
        pane.setHgap(2);

        Button button = new Button("Ok");
        pane.add(label, 0, 0);
        pane.add(button, 0, 1);
        pane.setAlignment(Pos.CENTER);
        button.setOnAction(e -> {
            stage.close();
        });

        stage.setScene(scene);
        scene.getStylesheets().add(PageWarning.class.getResource("WarningStyle.css").toExternalForm());
        stage.show();

    }

    public static PageWarning getLog() {
        return PAGEWARNING;
    }

}
