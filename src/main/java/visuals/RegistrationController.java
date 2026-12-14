package visuals;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class RegistrationController {
    //Auto-Close on Success
    @FXML
    private TextField firstnameField;
    @FXML
    private TextField lastnameField;
    @FXML
    private TextField usernameField;
    @FXML
    private DatePicker datePicker;
    @FXML
    public void onRegisterClick(ActionEvent event) {
        String username = usernameField.getText();
        String firstname =  firstnameField.getText();
        String lastname = lastnameField.getText();
        //Method GetFullName in Student.class


        //Date dateOfBirth = datePicker.getText();

        // Must send data in text fields directly to verification
        //Move to register Window
    }
}
