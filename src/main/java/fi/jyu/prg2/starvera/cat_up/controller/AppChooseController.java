package fi.jyu.prg2.starvera.cat_up.controller;

import fi.jyu.prg2.starvera.cat_up.CatUp;
import fi.jyu.prg2.starvera.cat_up.listener.RunningAppListener;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AppChooseController implements Initializable {
    @FXML
    private CheckBox notifyNewAppsCheckBox;

    @FXML
    private CheckBox notifySystemProcessesCheckBox;

    @FXML
    private CheckBox notifyDownloadsCheckBox;

    public static final BooleanProperty shouldScanSystemProcesses = new SimpleBooleanProperty(false);
    public static final BooleanProperty shouldScanProcesses = new SimpleBooleanProperty(true);
    public static final BooleanProperty shouldScanDownloadsFolder = new SimpleBooleanProperty(true);

    @FXML
    protected void onReturnButtonClick(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fi/jyu/prg2/starvera/cat_up/app_menu_view.fxml"));
        Scene currentScene = ((Node) event.getSource()).getScene();
        currentScene.setRoot(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        notifyNewAppsCheckBox.selectedProperty().bindBidirectional(shouldScanProcesses);
        notifyDownloadsCheckBox.selectedProperty().bindBidirectional(shouldScanDownloadsFolder);
        notifySystemProcessesCheckBox.selectedProperty().bindBidirectional(shouldScanSystemProcesses);


        notifyNewAppsCheckBox.selectedProperty().addListener(((observable, oldValue, newValue) -> {
            if (!shouldScanProcesses.get()){
                shouldScanSystemProcesses.set(false);
                CatUp.runningAppListener.stopReadingNewProcesses();
            }

            if (shouldScanProcesses.get()){
                CatUp.runningAppListener.startReadingNewProcesses(CatUp.catPopup :: showMessage);
            }
        }));

        notifyDownloadsCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            if (!shouldScanDownloadsFolder.get()){
                CatUp.downloadFolderListener.stopReadingDownloads();
            }
            if (shouldScanDownloadsFolder.get()){
                CatUp.downloadFolderListener.startReadingDownloads(CatUp.catPopup :: showMessage);
            }
        });

        notifySystemProcessesCheckBox.disableProperty().bind(shouldScanProcesses.not());
    }
}