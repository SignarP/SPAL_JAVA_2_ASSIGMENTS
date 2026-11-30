package bombastic.game.entities;

import javafx.scene.image.Image;

public class LifePowerUp extends PowerUp {

    public LifePowerUp(double x, double y, double size, Image image) {
        super(x, y, size, image);
    }

    @Override
    protected void apply(Player player) {
        player.increaseLife();
    }
}
