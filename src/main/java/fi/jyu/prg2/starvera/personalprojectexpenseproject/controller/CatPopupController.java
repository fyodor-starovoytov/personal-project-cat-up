package fi.jyu.prg2.starvera.personalprojectexpenseproject.controller;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.io.IOException;

public class CatPopupController {
    private static final String RESOURCE_ROOT =
            "/fi/jyu/prg2/starvera/personalprojectexpenseproject/";
    private static final double SCREEN_MARGIN = 24;

    @FXML private Label speechBubble;
    @FXML private ImageView catImage;

    private final PauseTransition speechTimer = new PauseTransition(Duration.seconds(3));
    private Stage popup;

    public static CatPopupController create(Stage owner) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                CatPopupController.class.getResource(RESOURCE_ROOT + "cat_popup_view.fxml"));
        Scene scene = new Scene(loader.load(), Color.TRANSPARENT);
        CatPopupController controller = loader.getController();
        controller.popup = new Stage(StageStyle.TRANSPARENT);
        controller.popup.initOwner(owner);
        controller.popup.setAlwaysOnTop(true);
        controller.popup.setResizable(false);
        controller.popup.setScene(scene);
        controller.popup.setOnHidden(event -> controller.speechTimer.stop());
        return controller;
    }

    @FXML
    private void initialize() {
        catImage.setImage(loadSprite());
        speechTimer.setOnFinished(event -> speechBubble.setVisible(false));
    }

    public void showMessage(String message) {
        speechBubble.setText(message);
        speechBubble.setVisible(true);
        Rectangle2D screen = Screen.getPrimary().getVisualBounds();
        popup.setWidth(220);
        popup.setHeight(160);
        popup.setX(screen.getMaxX() - popup.getWidth() - SCREEN_MARGIN);
        popup.setY(screen.getMaxY() - popup.getHeight() - SCREEN_MARGIN);
        popup.show();
        speechTimer.playFromStart();
    }

    @FXML
    private void dismiss() {
        popup.hide();
    }

    private Image loadSprite() {
        Image original = new Image(getClass().getResource(RESOURCE_ROOT + "cat_sprite.png").toExternalForm());
        PixelReader pixels = original.getPixelReader();
        int width = (int) original.getWidth();
        int height = (int) original.getHeight();
        int scale = 4;
        WritableImage sprite = new WritableImage(width * scale, height * scale);
        for (int y = 0; y < height * scale; y++) {
            for (int x = 0; x < width * scale; x++) {
                Color pixel = pixels.getColor(x / scale, y / scale);
                // The supplied sprite has a nearly white backdrop and dark fur.
                if (pixel.getRed() < 0.85 || pixel.getGreen() < 0.85 || pixel.getBlue() < 0.85) {
                    sprite.getPixelWriter().setColor(x, y, pixel);
                }
            }
        }
        return sprite;
    }
}
