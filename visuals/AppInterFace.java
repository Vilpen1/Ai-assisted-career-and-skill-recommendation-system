package visuals;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;

public class AppInterFace extends Application {
    @Override
    public void start(Stage stage) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("visuals.App.fxml"));
        stage.setTitle("AI GUI");
        stage.show();
    }
}