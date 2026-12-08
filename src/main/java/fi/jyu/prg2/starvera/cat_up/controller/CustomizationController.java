package fi.jyu.prg2.starvera.cat_up.controller;

import fi.jyu.prg2.starvera.cat_up.CatUp;
import fi.jyu.prg2.starvera.cat_up.model.CatPreferences;
import fi.jyu.prg2.starvera.cat_up.model.CatPreferencesStore;
import fi.jyu.prg2.starvera.cat_up.persistence.PropertiesPreferencesRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Paths;

public class CustomizationController {
    @FXML
    private ToggleGroup catColourGroup;

    @FXML
    private ToggleGroup speechFontGroup;

    @FXML
    private void initialize() throws IOException {
        CatPreferences saved = CatUp.catPreferencesStore.load();
        selectSavedChoice(catColourGroup, saved.getColour());
        selectSavedChoice(speechFontGroup, saved.getFontName());
    }

    private void selectSavedChoice(ToggleGroup group, String savedValue) {
        for (Toggle choice : group.getToggles()) {
            if (savedValue.equals(choice.getUserData())) {
                group.selectToggle(choice);
                return;
            }
        }
    }

    @FXML
    private void onPreviewCatClick(ActionEvent event) {
        Stage owner = (Stage) ((Node) event.getSource()).getScene().getWindow();

        PopupController catPopup = (PopupController)
                owner.getProperties().get(PopupController.class);

        String colour = (String) catColourGroup.getSelectedToggle().getUserData();
        String fontName = (String) speechFontGroup.getSelectedToggle().getUserData();
        CatPreferences preferences = new CatPreferences(colour, fontName);

        try {
            CatUp.catPreferencesStore.save(preferences);
        } catch (IOException e) {
            Alert error = new Alert(Alert.AlertType.ERROR);
            error.initOwner(owner);
            error.setHeaderText("Could not save cat preferences");
            error.setContentText(e.getMessage());
            error.showAndWait();
            return;
        }

        catPopup.setAppearance(preferences);
        catPopup.showMessage("Notes just opened!");
    }

    @FXML
    private void onReturnButtonClick(ActionEvent event) throws IOException {
        Parent menu = FXMLLoader.load(getClass().getResource(
                "/fi/jyu/prg2/starvera/cat_up/app_menu_view.fxml"));
        Scene scene = ((Node) event.getSource()).getScene();
        scene.setRoot(menu);
    }
}
