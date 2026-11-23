
package bombastic;

import java.util.HashMap;
import java.util.Map;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;

public class Model {

    private final SimpleObjectProperty<State> state = new SimpleObjectProperty<>(State.MAIN_MENU_ACTIVE);
    private final SimpleObjectProperty<Background> background;
    private final SimpleStringProperty arena = new SimpleStringProperty("Arena 1");

    public Model() {
        ImageLoader.load("/resources/images/bg1.png");
        ImageLoader.load("/resources/images/bg2.png");
        ImageLoader.load("/resources/images/bg3.png");
        background = new SimpleObjectProperty<>(createBackground("bg1.png"));
    }

    private Background createBackground(String imageName) {
        var image = ImageLoader.load("/resources/images/" + imageName);

        BackgroundImage backgroundImage = new BackgroundImage(
                image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1, 1, true, true, false, false)
        );
        return new Background(backgroundImage);
    }

    public SimpleObjectProperty<Background> backgroundProperty() {
        return background;
    }

    public SimpleObjectProperty<State> stateProperty() {
        return state;
    }

    public void setState(State state) {
        this.state.set(state);
    }

    public void setBackground(String imageName) {
        background.set(createBackground(imageName));
    }

    public SimpleStringProperty arenaProperty() {
        return arena;
    }

    public void setArena(String arenaName) {
        arena.set(arenaName);
    }

    public static final class ImageLoader {

        private static final Map<String, Image> IMAGES = new HashMap<>();

        private ImageLoader() {}

        public static Image load(String resourcePath) {
            return IMAGES.computeIfAbsent(resourcePath, path -> {
                var resource = Model.class.getResource(path);
                if (resource == null) {
                    throw new IllegalStateException("Image not found: " + path);
                }

                Image image = new Image(resource.toExternalForm());
                if (image.isError()) {
                    throw new IllegalStateException("Could not load image: " + path, image.getException());
                }
                return image;
            });
        }
    }
}
