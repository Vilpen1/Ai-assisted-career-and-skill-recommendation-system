package Visuals;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

/* Small helper shared by the controllers: loads an FXML screen into the current window (or a new one)
 * and shows alerts. Screens live in /FXML/. */

final class Navigator {
    private Navigator() {}

    private static FXMLLoader loaderFor(String fxml) {
        URL url = Navigator.class.getResource("/fxml/" + fxml);
        if (url == null) {
            throw new IllegalStateException("FXML file not found in resources: /FXML/" + fxml);
        }
        return new FXMLLoader(url);
    }

    /** Replaces the scene of the window that contains {@code from}; returns the new screen's controller. */
    static <T> T show(Node from, String fxml, String title) throws IOException {
        FXMLLoader loader = loaderFor(fxml);
        Parent root = loader.load();
        Stage stage = (Stage) from.getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle(title);
        stage.sizeToScene();
        stage.centerOnScreen();
        return loader.getController();
    }

    /** Opens the screen in a separate window; returns the new screen's controller. */
    static <T> T showNewWindow(String fxml, String title) throws IOException {
        FXMLLoader loader = loaderFor(fxml);
        Parent root = loader.load();
        Stage stage = new Stage();
        stage.setTitle(title);
        stage.setScene(new Scene(root));
        stage.show();
        return loader.getController();
    } // Useful for proofing the origin of command. login in Verify_Register and HomeController

    static void alert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    static void error(String title, String message) {
        alert(Alert.AlertType.ERROR, title, message);
    }

    static void info(String title, String message) {
        alert(Alert.AlertType.INFORMATION, title, message);
    }
}