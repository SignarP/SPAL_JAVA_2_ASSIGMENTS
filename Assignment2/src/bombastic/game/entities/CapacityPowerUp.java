package bombastic.game.entities;

import javafx.scene.image.Image;

public class CapacityPowerUp extends PowerUp {

    public CapacityPowerUp(double x, double y, double size, Image image) {
        super(x, y, size, image);
    }

    @Override
    protected void apply(Player player) {
        player.increaseMaxBombs();
    }
}
