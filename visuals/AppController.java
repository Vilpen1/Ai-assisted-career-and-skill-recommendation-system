package visuals;


import Sessions.Users;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.*;

import java.util.*;

public class AppController {
    @FXML
    private TextField Datelabel;
    @FXML
    private TextField firstnameField;
    @FXML
    private TextField lastnameField;
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private DatePicker datePicker;
    @FXML
    private Button btnLogin;
    @FXML
    private Button btnRegister;

    @FXML
    protected void onHelloClick() {
        Datelabel.setText("Hello World!");
    }

    @FXML
    public void onRegisterClick(ActionEvent event) {
        String username = usernameField.getText();
        String firstname =  firstnameField.getText();
        String lastname = lastnameField.getText();
        //Date dateOfBirth = datePicker.getText();
        if(event.getSource().equals(btnRegister)){

        }
        // Must send data in text fields directly to verification
        //Move to register Window
    }

    @FXML
    public void onLoginClick(ActionEvent event) {
        //Launches the next Window Automatically
        //Auto Close on Completion
        if (event.getSource().equals(btnLogin)){

        }
    }

    @FXML
    public void RegistrationWindow(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Registration.fxml"));
            Parent RegWindow = (Parent) loader.load();
            Stage stage = new Stage();
            stage.setTitle("Registration Window");
            stage.setScene(new Scene(RegWindow));
            stage.show();
        } catch (Exception e) {
            System.err.println("Problem Launching new window"+e.getMessage());;
        }
    }
}
