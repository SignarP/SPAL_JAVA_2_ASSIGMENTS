package bombastic.game.entities;

import javafx.scene.image.Image;

public class Explosion extends Entity {

    private double remainingTime;

    public Explosion(double x, double y, double size, double duration, Image image) {
        super(x, y, size, size, image);
        remainingTime = duration;
    }

    @Override
    public boolean isOccupying() {
        return false;
    }

    @Override
    public void interact(Entity other) {
        if (other instanceof Player player) {
            player.takeDamage(this);
        } else if (other instanceof DestructibleWall wall) {
            wall.markForRemoval();
        } else if (other instanceof Bomb bomb) {
            bomb.trigger();
        }
    }

    @Override
    public void update(double dt) {
        remainingTime -= dt;
        if (remainingTime <= 0) {
            markForRemoval();
        }
    }
}
