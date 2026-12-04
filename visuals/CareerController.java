package visuals;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.*;

public class CareerController {
    @FXML
    private ComboBox careerDegree;
    @FXML
    private ComboBox careerSkill;
    @FXML
    String[] dataDegree = new String[]{"ComputerScience","BioMed","Mathematics","English"};
    @FXML
    String[] dataSkill= new String[]{"Coding","Communication","Teamwork","ForeignLanguages"};
    public void initialize(){
        careerDegree.getItems().clear();
        careerDegree.getItems().addAll(dataDegree);
        careerSkill.getItems().clear();
        careerSkill.getItems().addAll(dataSkill);
    }

    @FXML
    public void TableView(){

    }
}