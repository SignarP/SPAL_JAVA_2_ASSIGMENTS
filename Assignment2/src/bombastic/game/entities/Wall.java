package bombastic.game.entities;

import javafx.scene.image.Image;

public class Wall extends TileEntity {

    public Wall(double x, double y, double size, Image image) {
        super(x, y, size, image, true);
    }
}
