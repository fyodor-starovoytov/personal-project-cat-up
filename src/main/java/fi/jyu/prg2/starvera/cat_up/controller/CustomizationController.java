package fi.jyu.prg2.starvera.cat_up.controller;

import fi.jyu.prg2.starvera.cat_up.CatUp;
import fi.jyu.prg2.starvera.cat_up.model.CatPreferences;
import fi.jyu.prg2.starvera.cat_up.model.Cat;
import fi.jyu.prg2.starvera.cat_up.persistence.PropertiesCatRepository;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class CustomizationController {
    @FXML
    private ToggleGroup catColourGroup;

    @FXML
    private ToggleGroup speechFontGroup;

    @FXML
    private MenuButton loadMenu;

    @FXML
    private Button saveButton;

    @FXML
    private VBox vbox;

    private final Path path = Paths.get(System.getProperty("user.home"), ".cat.properties");

    private final PropertiesCatRepository repo = new PropertiesCatRepository(path);

    private List<Cat> cats;

    @FXML
    private void initialize() throws IOException {
        CatPreferences saved = CatUp.catPreferencesStore.load();
        selectSavedChoice(catColourGroup, saved.getColour());
        selectSavedChoice(speechFontGroup, saved.getFontName());

        cats = repo.load();
        populateLoadMenu();

        saveButton.setOnAction(event ->{
            openCatCreateView();
        });
    }

    private void selectSavedChoice(ToggleGroup group, String savedValue) {
        for (Toggle choice : group.getToggles()) {
            if (savedValue.equals(choice.getUserData())) {
                group.selectToggle(choice);
                return;
            }
        }
    }

    private void openCatCreateView(){
        try {
            FXMLLoader loader = new FXMLLoader(Application.class.getResource("/fi/jyu/prg2/starvera/cat_up/catcreate.fxml"));
            Scene scene = new Scene(loader.load());
            CatCreateController controller = loader.getController();
            controller.setCatPreferences(new CatPreferences(
                    (String) catColourGroup.getSelectedToggle().getUserData(),
                    (String) speechFontGroup.getSelectedToggle().getUserData()));
            Stage stage = new Stage();
            stage.setTitle("Save preset");
            stage.setScene(scene);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setMinHeight(400);
            stage.setMinWidth(500);
            stage.showAndWait();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void populateLoadMenu() {
        loadMenu.getItems().clear();

        for (Cat cat : cats) {
            MenuItem item = new MenuItem(cat.getName());

            item.setOnAction(event -> {
                CatPreferences preferences = cat.getCatPreferences();

                selectSavedChoice(catColourGroup, preferences.getColour());
                selectSavedChoice(speechFontGroup, preferences.getFontName());
            });

            loadMenu.getItems().add(item);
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
