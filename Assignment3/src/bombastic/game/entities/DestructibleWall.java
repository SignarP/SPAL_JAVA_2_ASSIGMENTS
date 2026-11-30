package bombastic.game.entities;

import javafx.scene.image.Image;

public class DestructibleWall extends TileEntity {

    public DestructibleWall(double x, double y, double size, Image image) {
        super(x, y, size, image, true);
    }

    @Override
    public void interact(Entity other) {
        if (other instanceof Explosion) {
            markForRemoval();
        }
    }
}
