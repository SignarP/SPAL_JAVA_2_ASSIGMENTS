package bombastic.game.entities;

import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.function.Consumer;
import javafx.scene.input.KeyCode;
import javafx.scene.image.Image;

public abstract class Player extends Entity {

    private static final double DEFAULT_SPEED = 150;
    private static final int DEFAULT_LIVES = 1;
    private static final int DEFAULT_MAX_BOMBS = 1;
    private static final int DEFAULT_BOMB_RANGE = 1;
    private static final double TILE_SIZE = 32;

    private final List<Entity> entities;
    private final Image bombImage;
    private final Image explosionImage;
    private final Consumer<Bomb> bombSpawner;
    private final Consumer<Explosion> explosionSpawner;
    private final KeyCode upKey;
    private final KeyCode downKey;
    private final KeyCode leftKey;
    private final KeyCode rightKey;
    private final KeyCode bombKey;
    private final Set<Explosion> damagedBy = new HashSet<>();

    private volatile boolean movingUp;
    private volatile boolean movingDown;
    private volatile boolean movingLeft;
    private volatile boolean movingRight;
    private volatile int lives = DEFAULT_LIVES;
    private volatile int maxBombs = DEFAULT_MAX_BOMBS;
    private volatile int bombRange = DEFAULT_BOMB_RANGE;
    private volatile double speed = DEFAULT_SPEED;
    private volatile int activeBombs;

    protected Player(
            double x,
            double y,
            Image image,
            List<Entity> entities,
            Image bombImage,
            Image explosionImage,
            Consumer<Bomb> bombSpawner,
            Consumer<Explosion> explosionSpawner,
            KeyCode upKey,
            KeyCode downKey,
            KeyCode leftKey,
            KeyCode rightKey,
            KeyCode bombKey) {
        super(x, y, 28, 28, image);
        this.entities = entities;
        this.bombImage = bombImage;
        this.explosionImage = explosionImage;
        this.bombSpawner = bombSpawner;
        this.explosionSpawner = explosionSpawner;
        this.upKey = upKey;
        this.downKey = downKey;
        this.leftKey = leftKey;
        this.rightKey = rightKey;
        this.bombKey = bombKey;
    }

    @Override
    public boolean isOccupying() {
        return true;
    }

    @Override
    public void interact(Entity other) {
        if (other instanceof PowerUp powerUp) {
            powerUp.interact(this);
        }
    }

    @Override
    public void update(double dt) {
        double horizontal = (movingRight ? 1 : 0) - (movingLeft ? 1 : 0);
        double vertical = (movingDown ? 1 : 0) - (movingUp ? 1 : 0);

        if (horizontal == 0 && vertical == 0) {
            return;
        }

        if (horizontal != 0 && vertical != 0) {
            horizontal /= Math.sqrt(2);
            vertical /= Math.sqrt(2);
        }

        double distance = speed * dt;
        moveToIfClear(getX() + horizontal * distance, getY());
        moveToIfClear(getX(), getY() + vertical * distance);
    }

    public boolean keyPressed(KeyCode key) {
        if (key == bombKey) {
            placeBomb();
            return true;
        }
        return setKeyState(key, true);
    }

    public boolean keyReleased(KeyCode key) {
        return setKeyState(key, false);
    }

    public void stopMoving() {
        movingUp = false;
        movingDown = false;
        movingLeft = false;
        movingRight = false;
    }

    public void placeBomb() {

        if (activeBombs >= maxBombs) {
            return;
        }

        double centerX = getX() + getWidth() / 2;
        double centerY = getY() + getHeight() / 2;

        
        int column = (int) Math.floor(centerX / TILE_SIZE);
        int row = (int) Math.floor(centerY / TILE_SIZE);
        double bombX = column * TILE_SIZE;
        double bombY = row * TILE_SIZE;

        for (Entity entity : entities) {
            if (entity instanceof Bomb bomb
                    && bomb.getX() == bombX
                    && bomb.getY() == bombY) {
                return;
            }
        }

        activeBombs++;
        Bomb bomb = new Bomb(
                bombX,
                bombY,
                TILE_SIZE,
                this,
                bombRange,
                bombImage,
                explosionImage,
                () -> activeBombs--,
                explosionSpawner);
        bombSpawner.accept(bomb);
    }

    public boolean isDead() {
        return lives <= 0;
    }

    public void increaseMaxBombs() {
        maxBombs++;
    }

    public void increaseBombRange() {
        bombRange++;
    }

    public void increaseSpeed() {
        speed *= 1.20;
    }

    public void increaseLife() {
        lives++;
    }

    public void takeDamage(Explosion explosion) {
        if (damagedBy.add(explosion)) {
            lives = Math.max(0, lives - 1);
        }
    }

    private boolean setKeyState(KeyCode key, boolean pressed) {
        if (key == upKey) {
            movingUp = pressed;
        } else if (key == downKey) {
            movingDown = pressed;
        } else if (key == leftKey) {
            movingLeft = pressed;
        } else if (key == rightKey) {
            movingRight = pressed;
        } else {
            return false;
        }
        return true;
    }

    private void moveToIfClear(double x, double y) {
        for (Entity entity : entities) {
            if (entity == this || !entity.isOccupying()) {
                continue;
            }

            boolean overlaps = x < entity.getX() + entity.getWidth()
                    && x + getWidth() > entity.getX()
                    && y < entity.getY() + entity.getHeight()
                    && y + getHeight() > entity.getY();
            if (overlaps) {
                return;
            }
        }

        setPosition(x, y);
    }
}
