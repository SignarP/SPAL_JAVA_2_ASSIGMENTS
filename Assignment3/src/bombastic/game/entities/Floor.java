package bombastic.game.entities;

import javafx.scene.image.Image;

public class Floor extends TileEntity {

    public Floor(double x, double y, double size, Image image) {
        super(x, y, size, image, false);
    }
}
