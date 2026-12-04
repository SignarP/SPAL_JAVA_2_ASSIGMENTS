package bombastic.game;

import bombastic.Model.ImageLoader;
import bombastic.game.entities.BluePlayer;
import bombastic.game.entities.Bomb;
import bombastic.game.entities.CapacityPowerUp;
import bombastic.game.entities.DestructibleWall;
import bombastic.game.entities.Entity;
import bombastic.game.entities.Explosion;
import bombastic.game.entities.Floor;
import bombastic.game.entities.LifePowerUp;
import bombastic.game.entities.PowerUp;
import bombastic.game.entities.RangePowerUp;
import bombastic.game.entities.RedPlayer;
import bombastic.game.entities.SpeedPowerUp;
import bombastic.game.entities.Wall;
import bombastic.game.CollisionDetection.Collision;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;

public class GameModel {

    private static final Image GRASS_IMAGE = ImageLoader.load("/resources/assets/terrain/grass.png");
    private static final Image WALL_IMAGE = ImageLoader.load("/resources/assets/terrain/wall.png");
    private static final Image CRATE_IMAGE = ImageLoader.load("/resources/assets/terrain/crate.png");
    private static final Image RED_PLAYER_IMAGE = ImageLoader.load("/resources/assets/players/red_down_0.png");
    private static final Image BLUE_PLAYER_IMAGE = ImageLoader.load("/resources/assets/players/blue_down_0.png");
    
    private static final Image BOMB_IMAGE = ImageLoader.load("/resources/assets/bombs/bomb_0.png");
    private static final Image EXPLOSION_IMAGE = ImageLoader.load("/resources/assets/explosions/explosion_3.png");

    private static final Image CAPACITY_IMAGE = ImageLoader.load("/resources/assets/powerups/capacity.png");
    private static final Image RANGE_IMAGE = ImageLoader.load("/resources/assets/powerups/range.png");
    private static final Image SPEED_IMAGE = ImageLoader.load("/resources/assets/powerups/speed.png");
    private static final Image LIFE_IMAGE = ImageLoader.load("/resources/assets/powerups/life.png");

    private static final int TILE_SIZE = 32;

    private static final int GRASS = 0;
    private static final int SOLID_WALL = 1;
    private static final int BREAKABLE_WALL = 2;
    private static final int BLUE_PLAYER = 3;
    private static final int RED_PLAYER = 4;

    private static final int[][] MAP1 = {
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
        {1, 4, 0, 2, 0, 2, 0, 0, 2, 0, 2, 0, 0, 2, 0, 0, 1},
        {1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1},
        {1, 2, 0, 2, 0, 0, 2, 0, 2, 0, 0, 2, 0, 2, 0, 2, 1},
        {1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1},
        {1, 0, 2, 0, 2, 0, 0, 2, 0, 2, 0, 2, 0, 0, 2, 0, 1},
        {1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1},
        {1, 2, 0, 0, 2, 0, 2, 0, 0, 2, 0, 2, 0, 2, 0, 2, 1},
        {1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1},
        {1, 0, 2, 0, 0, 2, 0, 2, 0, 0, 2, 0, 2, 0, 0, 3, 1},
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
    };

    private static final int[][] MAP2 = {
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
        {1, 0, 0, 2, 0, 2, 0, 0, 2, 0, 2, 0, 0, 2, 0, 0, 1},
        {1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1},
        {1, 2, 0, 2, 0, 0, 2, 0, 2, 0, 0, 2, 0, 2, 0, 2, 1},
        {1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1},
        {1, 0, 2, 0, 2, 0, 0, 2, 0, 2, 0, 2, 0, 0, 2, 0, 1},
        {1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1},
        {1, 2, 0, 0, 2, 0, 2, 0, 0, 2, 0, 2, 0, 2, 0, 2, 1},
        {1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1},
        {1, 4, 2, 0, 0, 2, 0, 2, 0, 0, 2, 0, 2, 0, 0, 3, 1},
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
    };
    private static final int[][] MAP3 = {
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
        {1, 4, 0, 2, 0, 2, 0, 0, 2, 0, 2, 0, 0, 2, 0, 4, 1},
        {1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1},
        {1, 2, 0, 2, 0, 0, 2, 0, 2, 0, 0, 2, 0, 2, 0, 2, 1},
        {1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1},
        {1, 0, 2, 0, 2, 0, 0, 2, 0, 2, 0, 2, 0, 0, 2, 0, 1},
        {1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1},
        {1, 2, 0, 0, 2, 0, 2, 0, 0, 2, 0, 2, 0, 2, 0, 2, 1},
        {1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1},
        {1, 0, 2, 0, 0, 2, 0, 2, 0, 0, 2, 0, 2, 0, 0, 3, 1},
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
    };

    private final List<Entity> entities = new ArrayList<>();
    private final List<Entity> entityView = Collections.unmodifiableList(entities);
    private RedPlayer redPlayer;
    private BluePlayer bluePlayer;
    private int[][] currentMap;
    private final Random random = new Random();
    private boolean gameOver;
    private String gameResult;

    public GameModel(String arena) {
        setCurrentMap(arena);
        initializeArena();
    }

    public List<Entity> getEntities() {
        return entityView;
    }

    public void update(double dt) {
        if (gameOver) {
            return;
        }

        for (Entity entity : new ArrayList<>(entities)) {
            if (entity instanceof Bomb bomb) {
                bomb.setArenaSnapshot(entities);
            }
            entity.update(dt);
        }
    }

    public void processCollisions(List<Collision> collisions) {
        if (gameOver) {
            return;
        }

        for (Collision collision : collisions) {
            Entity first = collision.first();
            Entity second = collision.second();
            first.interact(second);
            second.interact(first);
        }
    }

    public void removeDeadEntities() {
        List<Entity> removed = new ArrayList<>();

        for (Entity entity : entities) {
            if (entity.isRemoved()) {
                removed.add(entity);
            }
        }

        for (Entity entity : removed) {
            entities.remove(entity);
            if (entity instanceof DestructibleWall wall) {
                spawnPowerUpChance(wall.getX(), wall.getY());
            }
        }
    }

    public void checkGameEnd() {

        if (gameOver || redPlayer == null || bluePlayer == null) {
            return;
        }

        boolean redDead = redPlayer.isDead();
        boolean blueDead = bluePlayer.isDead();

        
        if (redDead && blueDead) {
            gameOver = true;
            gameResult = "Draw";
        } else if (redDead) {
            gameOver = true;
            gameResult = "Blue player wins";
        } else if (blueDead) {
            gameOver = true;
            gameResult = "Red player wins";
        }
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public String getGameResult() {
        return gameResult;
    }

    public void reset() {
        entities.clear();
        redPlayer = null;
        bluePlayer = null;
        gameOver = false;
        gameResult = "";
        initializeArena();
    }

    public void setCurrentMap(String arena) {
        currentMap = switch (arena) {
            case "Arena 1" -> MAP1;
            case "Arena 2" -> MAP2;
            case "Arena 3" -> MAP3;
            default -> throw new IllegalArgumentException("Unknown arena: " + arena);
        };
    }

    public boolean keyPressed(KeyCode key) {
        boolean redHandled = redPlayer.keyPressed(key);
        boolean blueHandled = bluePlayer.keyPressed(key);
        return redHandled || blueHandled;
    }

    public boolean keyReleased(KeyCode key) {
        boolean redHandled = redPlayer.keyReleased(key);
        boolean blueHandled = bluePlayer.keyReleased(key);
        return redHandled || blueHandled;
    }

    public void stopPlayers() {
        redPlayer.stopMoving();
        bluePlayer.stopMoving();
    }

    private void initializeArena() {
        for (int row = 0; row < currentMap.length; row++) {
            for (int column = 0; column < currentMap[row].length; column++) {
                double x = column * TILE_SIZE;
                double y = row * TILE_SIZE;
                int tileType = currentMap[row][column];

                entities.add(new Floor(x, y, TILE_SIZE, GRASS_IMAGE));

                switch (tileType) {
                    case GRASS:
                        break;
                    case SOLID_WALL:
                        entities.add(new Wall(x, y, TILE_SIZE, WALL_IMAGE));
                        break;
                    case BREAKABLE_WALL:
                        entities.add(new DestructibleWall(x, y, TILE_SIZE, CRATE_IMAGE));
                        break;
                    case BLUE_PLAYER:
                        bluePlayer = new BluePlayer(
                                x, y, BLUE_PLAYER_IMAGE, entities,
                                BOMB_IMAGE, EXPLOSION_IMAGE,
                                this::addEntity,
                                this::addEntity);
                        entities.add(bluePlayer);
                        break;
                    case RED_PLAYER:
                        redPlayer = new RedPlayer(
                                x, y, RED_PLAYER_IMAGE, entities,
                                BOMB_IMAGE, EXPLOSION_IMAGE,
                                this::addEntity,
                                this::addEntity);
                        entities.add(redPlayer);
                        break;
                    default:
                        throw new IllegalStateException("Unknown tile type: " + tileType);
                }
            }
        }
    }

    private void addEntity(Entity entity) {
        entities.add(entity);
    }

    private void spawnPowerUpChance(double x, double y) {
        if (random.nextDouble() >= 0.35) {
            return;
        }

        int type = random.nextInt(4);
        PowerUp powerUp = switch (type) {
            case 0 -> new CapacityPowerUp(x, y, TILE_SIZE, CAPACITY_IMAGE);
            case 1 -> new RangePowerUp(x, y, TILE_SIZE, RANGE_IMAGE);
            case 2 -> new SpeedPowerUp(x, y, TILE_SIZE, SPEED_IMAGE);
            default -> new LifePowerUp(x, y, TILE_SIZE, LIFE_IMAGE);
        };
        entities.add(powerUp);
    }

}
