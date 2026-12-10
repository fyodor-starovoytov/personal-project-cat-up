package fi.jyu.prg2.starvera.cat_up.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class CatCreateController implements Initializable{

    @FXML
    private Button backButton, confirmButton;

    @FXML
    private ToggleGroup presetGroup;

    @FXML
    private TextField nameField;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        backButton.setOnAction(event ->{
            closeView();
        });
        confirmButton.setOnAction(event -> {
            savePreset();
        });
    }

    private void closeView(){
        Stage window = (Stage) backButton.getScene().getWindow();
        window.close();
    }

    private void savePreset(){
        if(nameField.getText().isEmpty())
            return;
        for (Toggle choice : presetGroup.getToggles()) {
            if (choice.isSelected()) {
                RadioButton button = (RadioButton) choice;
                button.setText(nameField.getText());
                return;
            }
        }
    }
}
