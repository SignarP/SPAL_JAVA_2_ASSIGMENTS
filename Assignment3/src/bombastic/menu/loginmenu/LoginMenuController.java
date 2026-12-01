package bombastic.menu.loginmenu;

import bombastic.State;
import bombastic.menu.chatmenu.ChatMenuController;
import javafx.application.Platform;

import java.util.function.Consumer;

public class LoginMenuController {
    private final LoginMenuModel model;
    private final LoginMenuView view;
    private final ChatMenuController chatController;
    private final Consumer<State> changeState;

    public LoginMenuController(ChatMenuController chatController, Consumer<State> changeState) {
        this.chatController = chatController;
        this.changeState = changeState;
        model = new LoginMenuModel();
        view = new LoginMenuView(model, this::login, this::openMainMenu);
    }

    private void login() {
        String username = model.usernameProperty().get();
        String address = model.addressProperty().get();
        String portText = model.portProperty().get();

        if (username == null || username.isBlank()) {
            model.setError("Login failed: username is required");
            return;
        }

        int port;
        try {
            port = Integer.parseInt(portText);
        } catch (NumberFormatException exception) {
            model.setError("Login failed: invalid port");
            return;
        }

        model.setError("Connecting...");
        chatController.login(username.trim(), address.trim(), port,
                success -> Platform.runLater(() -> {
                    if (success) {
                        model.setError("");
                        changeState.accept(State.CHAT_MENU_ACTIVE);
                    } else {
                        model.setError("Login failed: username is already in use");
                    }
                }),
                error -> model.setError("Login failed: " + error));
    }

    private void openMainMenu() {
        model.setError("");
        changeState.accept(State.MAIN_MENU_ACTIVE);
    }

    public LoginMenuView getView() {
        return view;
    }
}
