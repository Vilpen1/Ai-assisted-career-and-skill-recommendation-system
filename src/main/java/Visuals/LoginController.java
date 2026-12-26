package Visuals;

import Service.Verify_Login;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.*;


/// Connect the Service to GUI then add buttons
/// Tableview is far but essential mock data by fair
/// All tests in main are data to be stored in Database
/// Rule is Service Package has Database access

public class LoginController {
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;

    @FXML
    private Button btnLogin;
    @FXML
    private Button btnRegister;



    @FXML
    public void onLoginClick() {
        String username = usernameField.getText() == null ? "" : usernameField.getText().trim();
        String password = passwordField.getText() == null ? "" : passwordField.getText();
        if (username.isEmpty() || password.isEmpty()) {
            Navigator.error("Login Failed", "Please enter your username and password.");
            return;
        }
        Verify_Login attempt = new Verify_Login();
        if (!attempt.Login(username, password)) {
            Navigator.error("Login Failed", "Wrong username or password. Try again or Register.");
            passwordField.clear();
            return;
        }
        try {
            HomeController controller = Navigator.show(btnLogin, "HomeScreen.fxml", "Home Screen");
            if (attempt.isStudent()) {
                controller.setStudentUser(attempt.getStudentUser());
            } else if (attempt.isAdvisor()) {
                controller.setCareerAdvisor(attempt.getCareerAdvisor());
            }
        } catch (Exception e) {
            System.err.println("Problem Launching Home Screen Window " + e.getMessage());
            Navigator.error("Login Failed", "The home screen could not be opened: " + e.getMessage());
        }
    }
    //If login comes back as false you will crash the system if allowed to "login"

    @FXML
    public void RegistrationWindowClick() {
        try {
            RegistrationController controller = Navigator.show(btnRegister, "Registration.fxml", "Registration");
            controller.setAdvisorMode(false);
        } catch (Exception e) {
            System.err.println("Problem Launching Reg window " + e.getMessage());
            Navigator.error("Registration Failed", "The registration form could not be opened: " + e.getMessage());
        }
    }

    /* Share <service> Package Access to other Controllers */
} //03