package fi.jyu.prg2.starvera.cat_up;

import com.sun.jna.platform.unix.Resource;
import fi.jyu.prg2.starvera.cat_up.controller.PopupController;
import fi.jyu.prg2.starvera.cat_up.listener.DownloadFolderListener;
import fi.jyu.prg2.starvera.cat_up.listener.RunningAppListener;
import fi.jyu.prg2.starvera.cat_up.model.CatPreferencesStore;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class CatUp extends Application {
    RunningAppListener runningAppListener = new RunningAppListener();
    DownloadFolderListener downloadFolderListener = new DownloadFolderListener();
//    ResourcesListener resourcesListener = new ResourcesListener();

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(CatUp.class.getResource("app_menu_view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();

        PopupController catPopup = PopupController.create();
        catPopup.setAppearance(CatPreferencesStore.load());
        stage.getProperties().put(PopupController.class, catPopup);
        stage.setOnCloseRequest(event -> catPopup.hide());

        runningAppListener.startReadingNewProcesses(catPopup::showMessage);
        downloadFolderListener.startReadingDownloads(catPopup::showMessage);
//        resourcesListener.startReadingCpuUsage(catPopup::showMessage);

    }
}
