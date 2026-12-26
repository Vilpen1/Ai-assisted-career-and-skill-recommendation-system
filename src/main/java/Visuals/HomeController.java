package Visuals;

import Service.CareerCatalogService;
import Session.Career;
import Session.CareerAdvisor;
import Session.StudentUser;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.*;
import javafx.scene.control.*;

//Simple CSS to enhance the home screen

public class HomeController {
    private StudentUser  studentUser;
    private CareerAdvisor careerAdvisor; //One of these will always have a value
    //Role Based Access

    @FXML
    private TextField searchField;
    @FXML
    private Button userButton;
    @FXML
    private Button viewProfile; // opens the dashboard for the logged-in role
    @FXML
    private Button logoutButton;
    @FXML
    private Label welcomeLabel;

    @FXML
    private TableView<Career> careerTable;
    @FXML
    private TableColumn<Career, String> careerColumn;
    @FXML
    private TableColumn<Career, String> descriptionColumn;

    private final ObservableList<Career> careers = FXCollections.observableArrayList();
    private FilteredList<Career> filtered;

    @FXML
    public void initialize() {
        careerColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCareerName()));
        descriptionColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCareerDescription()));

        careers.setAll(new CareerCatalogService().allCareers());
        filtered = new FilteredList<>(careers, c -> true);
        careerTable.setItems(filtered);
        careerTable.setPlaceholder(new Label("No careers have been added yet."));

        searchField.textProperty().addListener((obs, old, text) -> {
            String q = text == null ? "" : text.trim().toLowerCase();
            filtered.setPredicate(c -> q.isEmpty()
                    || c.getCareerName().toLowerCase().contains(q)
                    || c.getCareerDescription().toLowerCase().contains(q)
                    || c.getCareerProf().toLowerCase().contains(q));
        });
    }


    @FXML
    private void viewCareerProfile() {
        try {
            if (careerAdvisor != null) {
                CADController controller = Navigator.show(viewProfile, "CAD.fxml", "Advisor Dashboard");
                controller.setCareerAdvisor(careerAdvisor);
            } else if (studentUser != null) {
                SUDController controller = Navigator.show(viewProfile, "SUD.fxml", "Student Dashboard");
                controller.setStudentUser(studentUser);
            }
        } catch (Exception e) {
            System.err.println("Problem Launching dashboard " + e.getMessage());
            Navigator.error("Dashboard", "The dashboard could not be opened: " + e.getMessage());
        }
    }

    @FXML
    private void onLogout() {
        try {
            Navigator.show(logoutButton, "Login.fxml", "Login");
        } catch (Exception e) {
            System.err.println("Problem returning to Login " + e.getMessage());
        }
    }


    public void setCareerAdvisor(CareerAdvisor careerAdvisor) {
        this.careerAdvisor = careerAdvisor;
        this.studentUser = null;
        userButton.setText(careerAdvisor.getUsername());
        welcomeLabel.setText("Signed in as advisor " + careerAdvisor.getUsername());
        viewProfile.setText("Advisor Dashboard");
    }
    public void setStudentUser(StudentUser studentUser) {
        this.studentUser = studentUser;
        this.careerAdvisor = null;
        userButton.setText(studentUser.getUserName());
        welcomeLabel.setText("Welcome, " + studentUser.getProfile().getFullName());
        viewProfile.setText("My Dashboard");
    }
}