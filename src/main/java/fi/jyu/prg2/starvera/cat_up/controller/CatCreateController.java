package fi.jyu.prg2.starvera.cat_up.controller;

import fi.jyu.prg2.starvera.cat_up.model.Cat;
import fi.jyu.prg2.starvera.cat_up.model.CatPreferences;
import fi.jyu.prg2.starvera.cat_up.persistence.PropertiesCatRepository;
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
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class CatCreateController implements Initializable{

    @FXML
    private Button backButton, confirmButton;

    @FXML
    private ToggleGroup presetGroup;

    @FXML
    private TextField nameField;

    private CatPreferences catPreferences;
    private final List<Cat> cats = new ArrayList<>();
    private final Path path = Paths.get(System.getProperty("user.home"), ".cat.properties");
    private final PropertiesCatRepository repo = new PropertiesCatRepository(path);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        backButton.setOnAction(event ->{
            closeView();
        });
        confirmButton.setOnAction(event -> {
            savePreset();
        });
        try {
            cats.addAll(repo.load());
        }
        catch (IOException e){
            throw  new RuntimeException(e);
        }
        for (Toggle choice : presetGroup.getToggles()) {
            RadioButton button = (RadioButton) choice;
            button.setText(cats.get(Integer.parseInt(button.getId().substring(button.getId().length() - 1)) - 1).getName());
        }
    }

    public void setCatPreferences(CatPreferences catPreferences){
        this.catPreferences = catPreferences;
    }

    private void closeView(){
        Stage window = (Stage) backButton.getScene().getWindow();
        window.close();
    }

    private void savePreset() {
        if(nameField.getText().isEmpty() || nameField.getText().isBlank())
            return;
        for (Toggle choice : presetGroup.getToggles()) {
            if (choice.isSelected()) {
                RadioButton button = (RadioButton) choice;
                button.setText(nameField.getText());
                int index = Integer.parseInt(button.getId().substring(button.getId().length() - 1)) - 1;
                cats.get(index).setName(nameField.getText());
                cats.get(index).setCatPreferences(catPreferences);
                try {
                    repo.save(cats);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                return;
            }
        }
    }
}
