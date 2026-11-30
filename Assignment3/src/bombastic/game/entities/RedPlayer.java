package bombastic.game.entities;

import java.util.List;
import java.util.function.Consumer;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;

public class RedPlayer extends Player {

    public RedPlayer(
            double x,
            double y,
            Image image,
            List<Entity> entities,
            Image bombImage,
            Image explosionImage,
            Consumer<Bomb> bombSpawner,
            Consumer<Explosion> explosionSpawner) {
        super(
                x,
                y,
                image,
                entities,
                bombImage,
                explosionImage,
                bombSpawner,
                explosionSpawner,
                KeyCode.W,
                KeyCode.S,
                KeyCode.A,
                KeyCode.D,
                KeyCode.SPACE
        );
    }
}
