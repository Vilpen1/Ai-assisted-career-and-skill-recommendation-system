package visuals;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class RegistrationController {
//Auto Close on completion
    @FXML
    private TextField firstnameField;
    @FXML
    private TextField lastnameField;
    @FXML
    private TextField usernameField;
    @FXML
    public void onRegisterClick(ActionEvent event) {
        String username = usernameField.getText();
        String firstname =  firstnameField.getText();
        String lastname = lastnameField.getText();
        //Date dateOfBirth = datePicker.getText();

        // Must send data in text fields directly to verification
        //Move to register Window
    }
}
