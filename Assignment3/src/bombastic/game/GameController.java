
package bombastic.game;

import bombastic.State;
import javafx.beans.property.SimpleStringProperty;
import java.util.function.Consumer;

public class GameController {

    private final GameModel model;
    private final GameView view;
    private final Consumer<State> changeState;
    private final GameLoop gameLoop;

    public GameController(SimpleStringProperty selectedArena, Consumer<State> changeState) {
        this.changeState = changeState;
        model = new GameModel(selectedArena.get());
        selectedArena.addListener((observable, oldArena, newArena) ->
                model.setCurrentMap(newArena));
        view = new GameView(this::openMainMenu, model::reset, model);
        gameLoop = new GameLoop(model, view);

        view.visibleProperty().addListener((observable, oldValue, visible) -> {
            if (visible) {
                model.reset();
                view.requestFocus();
                gameLoop.start();
            } else {
                model.stopPlayers();
                gameLoop.stop();
            }
        });
    }

    private void openMainMenu() {
        changeState.accept(State.MAIN_MENU_ACTIVE);
    }

    public GameView getView() {
        return view;
    }
}
