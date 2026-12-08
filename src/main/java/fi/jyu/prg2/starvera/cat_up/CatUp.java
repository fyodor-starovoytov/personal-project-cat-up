package fi.jyu.prg2.starvera.cat_up;

import com.sun.jna.platform.unix.Resource;
import fi.jyu.prg2.starvera.cat_up.controller.AppChooseController;
import fi.jyu.prg2.starvera.cat_up.controller.PopupController;
import fi.jyu.prg2.starvera.cat_up.listener.DownloadFolderListener;
import fi.jyu.prg2.starvera.cat_up.listener.RunningAppListener;
import fi.jyu.prg2.starvera.cat_up.model.CatPreferencesStore;
import fi.jyu.prg2.starvera.cat_up.persistence.PropertiesPreferencesRepository;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Paths;

public class CatUp extends Application {
    public static CatPreferencesStore catPreferencesStore;
    public static RunningAppListener runningAppListener = new RunningAppListener();
    public static DownloadFolderListener downloadFolderListener = new DownloadFolderListener();
    public static PopupController catPopup;

    static {
        try {
            catPopup = PopupController.create();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void start(Stage stage) throws IOException {

        catPreferencesStore = new CatPreferencesStore(new PropertiesPreferencesRepository(
                Paths.get(System.getProperty("user.home"), ".cat-up.properties")));

        FXMLLoader fxmlLoader = new FXMLLoader(CatUp.class.getResource("app_menu_view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Cat-Up");
        stage.setScene(scene);
        stage.show();

        catPopup.setAppearance(catPreferencesStore.load());
        stage.getProperties().put(PopupController.class, catPopup);
        stage.setOnCloseRequest(event -> catPopup.hide());

        if (AppChooseController.shouldScanDownloadsFolder.get()) downloadFolderListener.startReadingDownloads(catPopup::showMessage);
        if (AppChooseController.shouldScanProcesses.get()) runningAppListener.startReadingNewProcesses(catPopup::showMessage);

    }
}
