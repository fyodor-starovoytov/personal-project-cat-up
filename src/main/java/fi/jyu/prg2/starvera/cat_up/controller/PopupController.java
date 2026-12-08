package fi.jyu.prg2.starvera.cat_up.controller;

import fi.jyu.prg2.starvera.cat_up.model.CatPreferences;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

public class PopupController {
    private static final String RESOURCES = "/fi/jyu/prg2/starvera/cat_up/";
    private static final double WIDTH = 280;
    private static final double HEIGHT = 160;
    private static final double MARGIN = 24;
    private final PauseTransition speechTimer =
            new PauseTransition(Duration.seconds(3));
    private final PauseTransition entranceTimer =
            new PauseTransition(Duration.seconds(6));
    private final PauseTransition exitTimer =
            new PauseTransition(Duration.seconds(2));
    @FXML
    private Label speechBubble;
    @FXML
    private ImageView catImage;
    private Stage popup;
    private boolean exiting;
    private String activeColour = "brown";
    private CatPreferences appearance = CatPreferences.DEFAULT;

    public static PopupController create() throws IOException {
        FXMLLoader loader = new FXMLLoader(resource("cat_pop_up.fxml"));
        Scene scene = new Scene(
                loader.load(), WIDTH, HEIGHT, Color.TRANSPARENT);
        PopupController controller = loader.getController();

        Stage stage = new Stage(StageStyle.TRANSPARENT);
        // An independent window can show while the main window is minimized.
        stage.setAlwaysOnTop(true);
        stage.setResizable(false);
        stage.setScene(scene);

        controller.popup = stage;
        stage.setOnHidden(event -> controller.reset());
        return controller;
    }

    private static URL resource(String filename) {
        return Objects.requireNonNull(
                PopupController.class.getResource(RESOURCES + filename),
                "Missing popup resource: " + filename);
    }

    @FXML
    private void initialize() {
        speechTimer.setOnFinished(event -> speechBubble.setVisible(false));
        entranceTimer.setOnFinished(event -> playCatAnimation("play", "play phase.gif"));
        exitTimer.setOnFinished(event -> popup.hide());
    }

    public void hide() {
        popup.hide();
    }

    public void setAppearance(CatPreferences preferences) {
        appearance = preferences;
    }

    public void showMessage(String message) {
        if (exiting) {
            return;
        }

        // Keep the same colour through the entrance, play and exit animations.
        activeColour = appearance.getColour();
        speechBubble.setFont(new Font(appearance.getFontName(), 13));
        speechBubble.setText(message);
        speechBubble.setVisible(true);
        playCatAnimation("entrance", "coming to screen phase.gif");

        Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
        popup.setX(bounds.getMaxX() - WIDTH - MARGIN);
        popup.setY(bounds.getMaxY() - HEIGHT - MARGIN);
        popup.show();

        speechTimer.playFromStart();
        entranceTimer.playFromStart();
    }

    @FXML
    private void dismiss() {
        if (exiting) {
            return;
        }

        exiting = true;
        speechTimer.stop();
        entranceTimer.stop();
        speechBubble.setVisible(false);
        playCatAnimation("exit", "end phase.gif");
        exitTimer.playFromStart();
    }

    private void playCatAnimation(String phase, String brownFilename) {
        String filename = "brown".equals(activeColour)
                ? brownFilename
                : "kitten-" + activeColour + "-" + phase + ".gif";
        playGif(filename);
    }

    private void playGif(String filename) {
        catImage.setImage(new Image(resource(filename).toExternalForm()));
    }

    private void reset() {
        speechTimer.stop();
        entranceTimer.stop();
        exitTimer.stop();
        catImage.setImage(null);
        exiting = false;
    }
}
