package visuals;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class AppInterFace extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("../src/main/resources/Login.fxml"));
        Scene scene = new Scene(loader.load(), 320, 240);
        stage.setTitle("AI GUI");
        stage.setScene(scene);
        stage.show();
    }
}