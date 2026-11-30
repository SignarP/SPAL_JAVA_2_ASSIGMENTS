package bombastic.game.entities;

import javafx.scene.image.Image;

public class SpeedPowerUp extends PowerUp {

    public SpeedPowerUp(double x, double y, double size, Image image) {
        super(x, y, size, image);
    }

    @Override
    protected void apply(Player player) {
        player.increaseSpeed();
    }
}
