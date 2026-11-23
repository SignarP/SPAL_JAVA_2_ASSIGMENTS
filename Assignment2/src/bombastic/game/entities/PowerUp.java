package bombastic.game.entities;

import javafx.scene.image.Image;

public abstract class PowerUp extends TileEntity {

    protected PowerUp(double x, double y, double size, Image image) {
        super(x, y, size, image, false);
    }

    @Override
    public void interact(Entity other) {
        if (other instanceof Player player) {
            apply(player);
            markForRemoval();
        }
    }

    protected abstract void apply(Player player);
}
