package Visuals;

import Service.Verify_Register;

import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDate;

public class RegistrationController {

    @FXML
    private Label titleLabel;
    @FXML
    private Label hintLabel;

    @FXML
    private Node studentFields; // name, gender, date of birth, address: hidden when registering an advisor

    @FXML
    private TextField firstnameField;

    @FXML
    private TextField lastnameField;

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private ComboBox<String> genderComboBox;

    @FXML
    private TextField addressField;

    @FXML
    private DatePicker dOb;

    @FXML
    private Button submitButton;

    @FXML
    private Button cancelbutton;

    @FXML
    private Button btnaddAdvisor;

    private boolean advisorMode = false;

    @FXML
    public void initialize() {
        genderComboBox.getItems().setAll("Man", "Woman", "Prefer Not To Say");
        hintLabel.setText(Verify_Register.USERNAME_RULE + "\n" + Verify_Register.PASSWORD_RULE);
        setAdvisorMode(false);
    }

    public void setAdvisorMode(boolean advisor) {
        this.advisorMode = advisor;
        studentFields.setVisible(!advisor);
        studentFields.setManaged(!advisor);
        submitButton.setVisible(!advisor);
        submitButton.setManaged(!advisor);
        btnaddAdvisor.setVisible(advisor);
        btnaddAdvisor.setManaged(advisor);
        titleLabel.setText(advisor ? "Advisor Registration" : "Student Registration");
    }

    @FXML
    public void onRegisterStudent() {
        if (firstnameField.getText().isBlank()
                || lastnameField.getText().isBlank()
                || usernameField.getText().isBlank()
                || passwordField.getText().isBlank()
                || genderComboBox.getValue() == null
                || dOb.getValue() == null) {
            Navigator.error("Invalid Registration", "Please complete all required fields.");
            return;
        }

        String fullname = firstnameField.getText().trim() + " " + lastnameField.getText().trim();
        String username = usernameField.getText().trim();
        String password = passwordField.getText();
        String gender = genderComboBox.getValue();
        String address = addressField.getText();
        LocalDate dob = dOb.getValue();

        String problem = new Verify_Register().registerStudent(fullname, gender, dob, address, username, password);
        if (problem != null) {
            Navigator.error("Invalid Registration", problem);
            return;
        }
        Navigator.info("Registered", "Your account has been created. You can now log in.");
        goToLogin();
    }
    @FXML
    public void RegisterAdvisor() {
        String problem = new Verify_Register().registerAdvisor(usernameField.getText().trim(), passwordField.getText());
        if (problem != null) {
            Navigator.error("Invalid Registration", problem);
            return;
        }
        Navigator.info("Registered", "The new advisor account has been created.");
        close();
    }

    @FXML
    public void onCancel() {
        if (advisorMode) {
            close();
        } else {
            goToLogin();
        }
    }

    private void close() {
        ((Stage) cancelbutton.getScene().getWindow()).close();
    }

    private void goToLogin() {
        try {
            Navigator.show(cancelbutton, "Login.fxml", "Login");
        } catch (Exception e) {
            System.err.println("Problem returning to Login " + e.getMessage());
        }
    }
}