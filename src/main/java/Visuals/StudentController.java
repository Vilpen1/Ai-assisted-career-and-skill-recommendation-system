package Visuals;

import Service.CareerCatalogService;
import Session.Student;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/* Read-only list of registered students for advisors. Passwords are never shown. */
public class StudentController {
    @FXML
    private TableView<Student> studentTable;
    @FXML
    private TableColumn<Student, String> nameCol;
    @FXML
    private TableColumn<Student, String> usernameCol;
    @FXML
    private TableColumn<Student, String> genderCol;
    @FXML
    private TableColumn<Student, String> dobCol;
    @FXML
    private TableColumn<Student, String> addressCol;

    @FXML
    public void initialize() {
        nameCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getFullName()));
        usernameCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getUserName()));
        genderCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getGender()));
        dobCol.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getDateOfBirth() == null ? "" : d.getValue().getDateOfBirth().toString()));
        addressCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getAddress()));
        studentTable.getItems().setAll(new CareerCatalogService().allStudents());
    }
}