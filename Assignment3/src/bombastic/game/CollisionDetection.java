package bombastic.game;

import bombastic.game.entities.Entity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

public final class CollisionDetection {

    static final int WORKER_COUNT = 4;

    private CollisionDetection() {}

    public record Collision(Entity first, Entity second) {}

    public static List<Collision> findCollisions(List<Entity> entities, ExecutorService executor) {

        List<Entity> snapshot = new ArrayList<>(entities);
        int taskCount = Math.min(WORKER_COUNT, snapshot.size());

        
        if (taskCount == 0) {
            return List.of();
        }

        int rowsPerTask = (snapshot.size() + taskCount - 1) / taskCount;
        List<Callable<List<Collision>>> tasks = new ArrayList<>();
        for (int start = 0; start < snapshot.size(); start += rowsPerTask) {
            int rowStart = start;
            int rowEnd = Math.min(start + rowsPerTask, snapshot.size());
            tasks.add(() -> findCollisions(snapshot, rowStart, rowEnd));
        }

        List<Collision> collisions = new ArrayList<>();

        try {
            for (var result : executor.invokeAll(tasks)) {
                collisions.addAll(result.get());
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Collision detection interrupted", exception);
        } catch (ExecutionException exception) {
            throw new IllegalStateException("Collision detecton failed", exception);
        }
        return collisions;
    }

    private static List<Collision> findCollisions(List<Entity> entities, int rowStart, int rowEnd) {

        List<Collision> collisions = new ArrayList<>();

        for (int i = rowStart; i < rowEnd; i++) {
            Entity first = entities.get(i);
            for (int j = i + 1; j < entities.size(); j++) {
                Entity second = entities.get(j);
                
                if (aabb(first, second)) {
                    collisions.add(new Collision(first, second));
                }
            }
        }
        return collisions;
    }

    private static boolean aabb(Entity a, Entity b) {
        return a.getX() + a.getWidth() > b.getX()
                && b.getX() + b.getWidth() > a.getX()
                && a.getY() + a.getHeight() > b.getY()
                && b.getY() + b.getHeight() > a.getY();
    }
}
