package bombastic.menu.chatmenu;

import bombastic.State;
import bombastic.networking.ChatClient;
import bombastic.networking.Message;
import javafx.application.Platform;

import java.util.function.Consumer;

public class ChatMenuController {

    private final ChatMenuModel model;
    private final ChatMenuView view;
    private final Consumer<State> changeState;
    private ChatClient client;
    private String username;

    public ChatMenuController(Consumer<State> changeState) {

        this.changeState = changeState;

        model = new ChatMenuModel();

        view = new ChatMenuView(
                model,
                this::sendMessage,
                this::openMainMenu
        );
    }

    public void login(String username, String address, int port,
                      Consumer<Boolean> loginResult, Consumer<String> loginError) {
        this.username = username;
        client = new ChatClient();
        client.connect(address, port, username,
                message -> handleMessage(message, loginResult),
                error -> Platform.runLater(() -> loginError.accept(error)));
    }

    private void handleMessage(Message message, Consumer<Boolean> loginResult) {
        Platform.runLater(() -> {
            switch (message.getType()) {
                case ACK -> {
                    if ("Login denied".equals(message.getPayload())) {
                        loginResult.accept(false);
                    } else {
                        model.clearMessages();
                        model.addMessage(message.getPayload());
                        loginResult.accept(true);
                    }
                }
                case CHAT -> model.addMessage(message.getSender().getName() + ": " + message.getPayload());
                case USER_LIST -> {
                    String payload = message.getPayload();
                    if (payload == null || payload.isBlank()) {
                        model.setUsers(new String[0]);
                    } else {
                        model.setUsers(payload.split(","));
                    }
                }
                case LOGIN -> {
                }
            }
        });
    }

    private void sendMessage() {
        String message = view.getMessageInput();

        if (!message.isBlank()) {
            if (client != null && client.isConnected()) {
                client.sendChat(message);
            } else {
                model.addMessage("System: Not connected");
            }
            view.clearMessageInput();
        }
    }

    private void openMainMenu() {
        if (client != null) {
            client.close();
            client = null;
        }
        changeState.accept(State.MAIN_MENU_ACTIVE);
    }

    public ChatMenuView getView() {
        return view;
    }
}