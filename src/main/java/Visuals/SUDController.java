package Visuals;

import Service.CareerUtilityService;
import Session.*;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.*;
import javafx.fxml.FXML;
import java.util.List;


/*
 *Student dashboard.
 *
 * A student can add/update/remove skills (with current and target levels), add degrees,
 * generate a ranked list of careers, shortlist careers and look back at earlier recommendations.
 * Skills are chosen from the Skills table so they always match what careers require.
 * */


public class SUDController {
    //Service & Session Layer Access
    private StudentUser SU;

    //Profile Controls
    @FXML
    private ComboBox<String> studentDegree;
    @FXML
    private ComboBox<String> studentSkill;
    @FXML
    private Spinner<Integer> currentLevelSpinner;
    @FXML
    private Spinner<Integer> targetLevelSpinner;
    @FXML
    private ListView<String> degreeList;
    @FXML
    private Label welcomeLabel;

    //Display Tables
    @FXML
    private TableView<CareerCompare> recommendTable;
    @FXML
    private TableColumn<CareerCompare,String> careerCol;
    @FXML
    private TableColumn<CareerCompare,Integer> scoreCol;
    @FXML
    private TableColumn<CareerCompare,String> gapsCol;

    /* ShortLists */
    @FXML
    private TableView<Career> shortlistTable;
    @FXML
    private TableColumn<Career,String> careerNameCol;
    @FXML
    private TableColumn<Career,String> profileCol;

    /*Skills Table*/

    @FXML
    private TableView<SkillProgress> skillTable;
    @FXML
    private TableColumn<SkillProgress,String> skillNameCol;
    @FXML
    private TableColumn<SkillProgress,Integer> currentLevelCol;
    @FXML
    private TableColumn<SkillProgress,Integer> targetLevelCol;
    @FXML
    private TableColumn<SkillProgress,Integer> gapCol;

    /* History */
    @FXML
    private TableView<RecommendHistory> historyTable;
    @FXML
    private TableColumn<RecommendHistory,String> historyCareerCol;
    @FXML
    private TableColumn<RecommendHistory,Integer> historyScoreCol;
    @FXML
    private TableColumn<RecommendHistory,String> historyMissingCol;
    @FXML
    private TableColumn<RecommendHistory,String> historyDateCol;

    @FXML
    private Button logoutButton;
    @FXML
    private Button backButton;

    @FXML
    public void initialize(){
        // Columns use lambdas rather than reflection so they do not depend on module "opens" settings.
        careerCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCareerName()));
        scoreCol.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getSuitScore()));
        gapsCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getMissingText()));

        careerNameCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCareerName()));
        profileCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCareerProf()));

        skillNameCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getSkillName()));
        currentLevelCol.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getCurrentLvL()));
        targetLevelCol.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getTargetLvL()));
        gapCol.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getGap()));

        historyCareerCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCareerName()));
        historyScoreCol.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getSuitScore()));
        historyMissingCol.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getMatched() + " matched / " + d.getValue().getMissing() + " missing"));
        historyDateCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getGeneratedText()));

        currentLevelSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                0, CareerUtilityService.MAX_LEVEL, 1));
        targetLevelSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                0, CareerUtilityService.MAX_LEVEL, 5));

        studentDegree.getItems().setAll(CareerUtilityService.DEGREES);

        // Selecting a skill row copies its levels into the spinners so they can be edited
        skillTable.getSelectionModel().selectedItemProperty().addListener((obs, old, row) -> {
            if (row != null) {
                studentSkill.setValue(row.getSkillName());
                currentLevelSpinner.getValueFactory().setValue(row.getCurrentLvL());
                targetLevelSpinner.getValueFactory().setValue(row.getTargetLvL());
            }
        });

        recommendTable.setPlaceholder(new Label("Press Generate to rank every career against your skills."));
        shortlistTable.setPlaceholder(new Label("Select a recommendation and press Shortlist."));
    }

    //Student Profile Edit Controls

    @FXML
    private void generateRecommendation(){
        if (SU.getSkills().isEmpty()) {
            Navigator.error("Recommendations", "Add at least one skill first so careers can be scored.");
            return;
        }
        SU.generateRecommendHistory();
        refreshRecommendations();
        refreshHistory();
    }

    //Adds

    @FXML
    private void addSkill(){
        String skillName = studentSkill.getValue();
        if(skillName==null){
            Navigator.error("Skills", "Choose a skill first.");
            return;
        }
        int current = currentLevelSpinner.getValue();
        int target = targetLevelSpinner.getValue();
        if (target < current) {
            Navigator.error("Skills", "The target level cannot be lower than the current level.");
            return;
        }
        if (!SU.addSkillGUI(skillName, current, target)) {
            Navigator.error("Skills", "\"" + skillName + "\" is not in the skills list.");
            return;
        }
        refreshSkills();
    }
    @FXML
    private void addDegree(){
        String degree = studentDegree.getValue();
        if(degree == null){
            Navigator.error("Degrees", "Choose a degree first.");
            return;
        }
        SU.addDegree(degree);
        degreeList.setItems(SU.getDegrees());
    }
    @FXML
    private void addToShortlist(){
        CareerCompare selected = recommendTable.getSelectionModel().getSelectedItem();
        if(selected == null){
            Navigator.error("Shortlist", "Select a career in the Recommendations table first.");
            return;
        }
        SU.saveToShortList(selected.getCareer());
        refreshShortlist();
    }

    //Removes

    @FXML
    private void removeFromShortlist(){
        Career selected = shortlistTable.getSelectionModel().getSelectedItem();
        if(selected == null){
            Navigator.error("Shortlist", "Select a shortlisted career to remove.");
            return;
        }
        SU.removeFromShortList(selected);
        refreshShortlist();
    }
    @FXML
    private void removeSkill() {
        SkillProgress selected = skillTable.getSelectionModel().getSelectedItem();
        if (selected == null){
            Navigator.error("Skills", "Select a skill in the Skill Progress table to remove.");
            return;
        }
        SU.deleteSkill(selected.getSkill());
        refreshSkills();
    }

    @FXML
    private void onBack() {
        try {
            HomeController controller = Navigator.show(backButton, "HomeScreen.fxml", "Home Screen");
            controller.setStudentUser(SU);
        } catch (Exception e) {
            System.err.println("Problem returning to Home " + e.getMessage());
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


    /* Auto-run methods */

    private void refreshDashboard(){
        refreshSkills();
        refreshRecommendations();
        refreshShortlist();
        refreshHistory();
        SU.loadDegree();
        degreeList.setItems(SU.getDegrees());
    }
    private void refreshSkills(){
        SU.loadskills();
        skillTable.setItems(SU.getSkills());
    }
    private void refreshRecommendations(){
        recommendTable.setItems(SU.getCareerComparisons());
    }
    private void refreshShortlist(){
        SU.loadShortList();
        shortlistTable.setItems(SU.getShortList());
    }
    private void refreshHistory(){
        SU.loadRecommendHistory();
        historyTable.setItems(SU.getRecommendHistory());
    }
    /* Loads */


//    @FXML
//    private void loadShortlist(){
//        SU.loadShortList();
//        shortlistTable.setItems(SU.getShortList());
//    }
//    @FXML
//    private void loadDegree(){
//        studentDegree.getItems().setAll(SU.loadDegree());
//    }

    //Important as it passes the current instance of Student to be utilised.
    public void setStudentUser(StudentUser SU){
        this.SU = SU;
        welcomeLabel.setText("Student Dashboard - " + SU.getProfile().getFullName());
        List<Skill> skills = SU.getAvailableSkills();
        studentSkill.getItems().setAll(skills.stream().map(Skill::getSkillName).toList());
        refreshDashboard();
    }
}