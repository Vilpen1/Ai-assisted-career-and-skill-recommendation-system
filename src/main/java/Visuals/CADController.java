package Visuals;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import Session.CareerAdvisor;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

public class CADController {
    private CareerAdvisor cad;

    @FXML
    private Button btnCareerProfileManager;
    @FXML
    private Button btnLogout;
    @FXML
    private Label welcomeLabel;

    @FXML
    public void viewProfile() {
        try {
            CPMController controller = Navigator.show(btnCareerProfileManager, "CPM.fxml", "Career Profile Manager");
            controller.setCA(cad);
        }
        catch (Exception e) {
            System.err.println("Failed to open Career Profile Manager: " + e.getMessage());
            Navigator.error("Career Profile Manager", "It could not be opened: " + e.getMessage());
        }
    }

    @FXML
    public void onViewStudents() {
        try {
            Navigator.showNewWindow("Students.fxml", "Registered Students");
        } catch (Exception e) {
            System.err.println("Problem Launching Students window " + e.getMessage());
            Navigator.error("Students", "The list could not be opened: " + e.getMessage());
        }
    }

    @FXML
    public void onRegisterAdvisor() {
        try {
            RegistrationController controller = Navigator.showNewWindow("Registration.fxml", "Register Advisor");
            controller.setAdvisorMode(true);
        }
        catch (Exception e) {
            System.err.println( "Problem Launching Registration Window " + e.getMessage());
            Navigator.error("Registration", "The form could not be opened: " + e.getMessage());
        }
    }

    @FXML
    public void onLogout() {
        try {
            Navigator.show(btnLogout, "Login.fxml", "Login");
        } catch (Exception e) {
            System.err.println("Problem returning to Login " + e.getMessage());
        }
    }

    public void setCareerAdvisor(CareerAdvisor cad) {
        this.cad = cad;
        welcomeLabel.setText("Signed in as " + cad.getUsername());
    }
}