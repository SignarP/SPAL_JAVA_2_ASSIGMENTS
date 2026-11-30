
package bombastic.game;

import bombastic.game.entities.Entity;
import bombastic.game.entities.Player;
import java.util.List;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.input.KeyEvent;

public class GameView extends StackPane {

    private final Canvas canvas;
    private final GameModel model;

    public GameView(Runnable exit, Runnable restart, GameModel model) {
        this.model = model;

        canvas = new Canvas(1000, 800);

        Button mainMenuButton = new Button("Main Menu");
        mainMenuButton.setFont(Font.font("System", FontWeight.BOLD, 20));
        mainMenuButton.setFocusTraversable(false);

        mainMenuButton.setOnAction(_ -> exit.run());

        Button restartButton = new Button("Restart Round");
        restartButton.setFont(Font.font("System", FontWeight.BOLD, 20));
        restartButton.setFocusTraversable(false);
        restartButton.setOnAction(_ -> {
            restart.run();
            requestFocus();
        });

        HBox controls = new HBox(12, mainMenuButton, restartButton);
        controls.setAlignment(Pos.CENTER);

        VBox gameLayout = new VBox(10, canvas, controls);
        gameLayout.setAlignment(Pos.CENTER);
        getChildren().add(gameLayout);
        setFocusTraversable(true);
        
        addEventHandler(KeyEvent.KEY_PRESSED, event -> {
            if (model.keyPressed(event.getCode())) {
                event.consume();
            }
        });

        addEventHandler(KeyEvent.KEY_RELEASED, event -> {
            if (model.keyReleased(event.getCode())) {
                event.consume();
            }
        });

        focusedProperty().addListener((observable, oldValue, focused) -> {
            if (!focused) {
                model.stopPlayers();
            }
        });
    }

    public void render(List<Entity> entities) {
        GraphicsContext gc = canvas.getGraphicsContext2D();

        gc.setFill(Color.LIGHTBLUE);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        for (Entity entity : entities) {
            if (!(entity instanceof Player)) {
                entity.render(gc);
            }
        }

        for (Entity entity : entities) {
            if (entity instanceof Player) {
                entity.render(gc);
            }
        }

        if (model.isGameOver()) {
            gc.setFill(Color.rgb(0, 0, 0, 0.70));
            gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
            
            gc.setFill(Color.RED);
            gc.setFont(Font.font("System", FontWeight.BOLD, 48));
            gc.fillText(model.getGameResult(), 350, 400);
        }
    }
}
