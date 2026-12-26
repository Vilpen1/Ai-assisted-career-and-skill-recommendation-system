package Visuals;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/*
 * CADController is for a Career Advisor. what do they see?
 *
 * LoginController is the Login Screen launches HomeController
 *
 * RegistrationController is the Registration Form
 *
 * StudentController is for the Student Profile
 *
 * Homescreen is the landing page Student and Career
 * Button to Profile that launches based on the session.Users.userRole
 * there is no backflow work pages are static */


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