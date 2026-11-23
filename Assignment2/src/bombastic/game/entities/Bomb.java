package bombastic.game.entities;

import java.util.List;
import java.util.function.Consumer;
import javafx.scene.image.Image;

public class Bomb extends Entity {

    private static final double DETONATION_TIME = 2.5;
    private final Player owner;
    private final int range;
    private final Image explosionImage;
    private final Runnable onDetonated;
    private final Consumer<Explosion> explosionSpawner;
    private double remainingTime = DETONATION_TIME;
    private boolean detonated;
    private boolean ownerHasLeft;

    public Bomb(
            double x,
            double y,
            double size,
            Player owner,
            int range,
            Image bombImage,
            Image explosionImage,
            Runnable onDetonated,
            Consumer<Explosion> explosionSpawner) {
        super(x, y, size, size, bombImage);
        this.owner = owner;
        this.range = range;
        this.explosionImage = explosionImage;
        this.onDetonated = onDetonated;
        this.explosionSpawner = explosionSpawner;
    }

    @Override
    public boolean isOccupying() {
        if (!ownerHasLeft) {
            return false;
        }
        return !isRemoved();
    }

    @Override
    public void interact(Entity other) {
        if (other instanceof Explosion) {
            trigger();
        }
    }

    @Override
    public void update(double dt) {
        if (!ownerHasLeft) {
            boolean ownerOverlaps = getX() < owner.getX() + owner.getWidth()
                    && owner.getX() < getX() + getWidth()
                    && getY() < owner.getY() + owner.getHeight()
                    && owner.getY() < getY() + getHeight();

        if (!ownerOverlaps) {
            ownerHasLeft = true;
        }
    }

        if (detonated) {
            return;
        }

        remainingTime -= dt;
        if (remainingTime <= 0) {
            trigger();
        }
    }

    public void trigger() {
        if (detonated) {
            return;
        }
        detonated = true;
        markForRemoval();
        onDetonated.run();

        spawnExplosion(getX(), getY());
        spawnLine(1, 0);
        spawnLine(-1, 0);
        spawnLine(0, 1);
        spawnLine(0, -1);
    }

    private void spawnLine(int dx, int dy) {
        for (int distance = 1; distance <= range; distance++) {
            double x = getX() + dx * getWidth() * distance;
            double y = getY() + dy * getHeight() * distance;
            if (x < 0 || y < 0) {
                return;
            }

            boolean blocked = false;
            List<Entity> arena = arenaSnapshot;
            for (Entity entity : arena) {
                if (!(entity instanceof Wall || entity instanceof DestructibleWall)) {
                    continue;}

                if (entity.getX() == x && entity.getY() == y) {
                    if (entity instanceof DestructibleWall) {
                        spawnExplosion(x, y);
                    }

                blocked = true;
                break;
                }
            }
            if (blocked) {
                return;
            }
            spawnExplosion(x, y);
        }
    }

    private List<Entity> arenaSnapshot = List.of();

    public void setArenaSnapshot(List<Entity> entities) {
        arenaSnapshot = List.copyOf(entities);
    }

    private void spawnExplosion(double x, double y) {
        explosionSpawner.accept(new Explosion(x, y, getWidth(), 0.55, explosionImage));
    }

}
