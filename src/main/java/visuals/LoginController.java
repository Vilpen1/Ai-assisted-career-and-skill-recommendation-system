package visuals;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.*;

public class LoginController {
    @FXML
    private TextField Datelabel;

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;

    @FXML
    private Button btnLogin;
    @FXML
    private Button btnRegister;

    @FXML
    protected void onHelloClick() {
        Datelabel.setText("Hello World!");
    }



    @FXML
    public void onLoginClick(ActionEvent event) {
        //Launches the next Window Automatically
        //Auto Close on Completion getStage() stage.close()
        //replace true with verification call
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("../src/main/resources/Career.fxml"));
            Parent CareerWindow = (Parent) loader.load();
            //Close current window
            Stage stage = (Stage) btnLogin.getScene().getWindow();
            stage.close();
            stage = new Stage();
            stage.setTitle("Career Profile Window");
            stage.setScene(new Scene(CareerWindow));
            stage.show(); //Open New Window
        } catch (Exception e) {
            System.err.println("Problem Launching new window: "+e.getMessage());;
        }

    }

    @FXML
    public void RegistrationWindow(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("../src/main/resources/Registration.fxml"));
            Parent RegWindow = (Parent) loader.load();
            Stage stage = (Stage) btnLogin.getScene().getWindow();
            stage.close();
            stage = new Stage();
            stage.setTitle("Registration Window");
            stage.setScene(new Scene(RegWindow));
            stage.show();
        } catch (Exception e) {
            System.err.println("Problem Launching new window: "+e.getMessage());;
        }
    }
}