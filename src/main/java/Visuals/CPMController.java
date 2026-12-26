package Visuals;

import Service.CareerCatalogService;
import Service.CareerUtilityService;
import Session.Career;
import Session.CareerAdvisor;
import Session.Requirements;
import Session.Skill;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.*;
import javafx.fxml.FXML;
import java.util.HashSet;

/* Description
 *
 * Editor for Career objects */

public class CPMController {
    private CareerAdvisor cad;
    private final CareerCatalogService catalog = new CareerCatalogService();
    private Career editing; // null means a new career is being created

    @FXML
    private TableView<Career> careerTable;
    @FXML
    private TableColumn<Career, String> nameCol;
    @FXML
    private TableColumn<Career, String> profileCol;

    @FXML
    private TextField careerNameField;
    @FXML
    private TextArea descriptionArea;
    @FXML
    private TextField  careerProfileField;
    @FXML
    private ListView<Skill> skillList;
    @FXML
    private ListView<String> degreeList;

    @FXML
    private Button saveCareerButton;
    @FXML
    private Button newButton;
    @FXML
    private Button deleteButton;
    @FXML
    private Button cancelButton; // Back to dashboard
    @FXML
    private Label modeLabel;

    @FXML
    public void initialize() {
        nameCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCareerName()));
        profileCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCareerProf()));

        skillList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        degreeList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        skillList.getItems().setAll(catalog.allSkills());
        degreeList.getItems().setAll(CareerUtilityService.DEGREES);

        careerTable.getSelectionModel().selectedItemProperty().addListener((obs, old, career) -> {
            if (career != null) {
                showCareer(career);
            }
        });
        reloadCareers();
        newCareer();
    }
    private void reloadCareers() {
        careerTable.getItems().setAll(catalog.allCareers());
    }

    private void showCareer(Career career) {
        editing = career;
        modeLabel.setText("Editing: " + career.getCareerName());
        careerNameField.setText(career.getCareerName());
        descriptionArea.setText(career.getCareerDescription());
        careerProfileField.setText(career.getCareerProf());

        skillList.getSelectionModel().clearSelection();
        for (int i = 0; i < skillList.getItems().size(); i++) {
            if (career.getRequirements().getSkills().contains(skillList.getItems().get(i))) {
                skillList.getSelectionModel().select(i);
            }
        }
        degreeList.getSelectionModel().clearSelection();
        for (int i = 0; i < degreeList.getItems().size(); i++) {
            if (career.getRequirements().getDegrees().contains(degreeList.getItems().get(i))) {
                degreeList.getSelectionModel().select(i);
            }
        }
        deleteButton.setDisable(false);
    }

    @FXML
    public void newCareer() {
        editing = null;
        careerTable.getSelectionModel().clearSelection();
        modeLabel.setText("New career");
        careerNameField.clear();
        descriptionArea.clear();
        careerProfileField.clear();
        skillList.getSelectionModel().clearSelection();
        degreeList.getSelectionModel().clearSelection();
        deleteButton.setDisable(true);
    }

    @FXML
    public void saveSaveCareerButton(){
        String name = careerNameField.getText() == null ? "" : careerNameField.getText().trim();
        String description = descriptionArea.getText() == null ? "" : descriptionArea.getText().trim();
        String profile = careerProfileField.getText() == null ? "" : careerProfileField.getText().trim();

        if (name.isEmpty() || description.isEmpty() || profile.isEmpty()) {
            Navigator.error("Career Profile", "Name, description and profile are all required.");
            return;
        }
        if (name.length() > 100 || profile.length() > 100) {
            Navigator.error("Career Profile", "Name and profile must be 100 characters or fewer.");
            return;
        }

        Requirements req = new Requirements(
                new HashSet<>(skillList.getSelectionModel().getSelectedItems()),
                new HashSet<>(degreeList.getSelectionModel().getSelectedItems()));

        Career career = editing == null
                ? new Career(name, description, profile, req)
                : new Career(editing.getCID(), name, description, profile, req);

        if (!career.save()) {
            Navigator.error("Career Profile", "The career could not be saved. Check the console for details.");
            return;
        }
        reloadCareers();
        newCareer();
        Navigator.info("Career Profile", "\"" + name + "\" was saved.");
    }

    @FXML
    public void deleteCareer() {
        if (editing == null) {
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete \"" + editing.getCareerName() + "\"? Student shortlists and recommendation history for it will be removed too.",
                ButtonType.OK, ButtonType.CANCEL);
        confirm.setHeaderText("Delete career");
        if (confirm.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
            return;
        }
        if (!editing.deleteCareerProfile()) {
            Navigator.error("Career Profile", "The career could not be deleted.");
            return;
        }
        reloadCareers();
        newCareer();
    }

    @FXML
    public void onBack() {
        try {
            CADController controller = Navigator.show(cancelButton, "CAD.fxml", "Advisor Dashboard");
            controller.setCareerAdvisor(cad);
        } catch (Exception e) {
            System.err.println("Problem returning to dashboard " + e.getMessage());
        }
    }

    public void setCA(CareerAdvisor cad) {this.cad = cad;}
}