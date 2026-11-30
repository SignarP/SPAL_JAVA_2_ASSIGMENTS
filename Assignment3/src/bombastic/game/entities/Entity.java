package bombastic.game.entities;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public abstract class Entity {

    private volatile double x;
    private volatile double y;
    private final double width;
    private final double height;
    private final Image image;
    private volatile boolean removed;

    protected Entity(double x, double y, double width, double height, Image image) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.image = image;
    }

    public abstract boolean isOccupying();

    public abstract void interact(Entity other);

    public abstract void update(double dt);

    public final double getX() {
        return x;
    }

    public final double getY() {
        return y;
    }

    public final double getWidth() {
        return width;
    }

    public final double getHeight() {
        return height;
    }

    protected final void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public final boolean isRemoved() {
        return removed;
    }

    public void markForRemoval() {
        removed = true;
    }

    public void render(GraphicsContext gc) {
        gc.drawImage(image, x, y, width, height);
    }
}
