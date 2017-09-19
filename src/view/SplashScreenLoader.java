package view;

import javafx.application.Preloader;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class SplashScreenLoader extends Preloader {

    private Stage splashScreen;

    public void start(Stage stage) throws Exception {
        stage.setTitle("CheckMate!");
        stage.initStyle(StageStyle.UNDECORATED);
        splashScreen = stage;
        splashScreen.setScene(createScene());
        splashScreen.show();
    }

    public Scene createScene() {

        try {
            AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("LoadingStyle.fxml"));
            Scene scene = new Scene(root);
            return scene;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;

    }

    @Override
    public void handleStateChangeNotification(StateChangeNotification event) {
        if (event.getType() == StateChangeNotification.Type.BEFORE_START) {
            splashScreen.hide();
        }
    }
}
