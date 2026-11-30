package bombastic.game.entities;

import java.util.List;
import java.util.function.Consumer;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;

public class BluePlayer extends Player {

    public BluePlayer(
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
                KeyCode.I,
                KeyCode.K,
                KeyCode.J,
                KeyCode.L,
                KeyCode.ENTER
        );
    }
}
