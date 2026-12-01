package bombastic.menu.loginmenu;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class LoginMenuView extends StackPane {
    public LoginMenuView(LoginMenuModel model, Runnable login, Runnable exit) {
        Label title = new Label("Join chat");
        title.setFont(Font.font("System", FontWeight.BOLD, 36));
        title.setTextFill(Color.RED);

        TextField username = new TextField();
        username.textProperty().bindBidirectional(model.usernameProperty());
        username.setPromptText("Username");
        username.setPrefWidth(250);

        TextField address = new TextField();
        address.textProperty().bindBidirectional(model.addressProperty());
        address.setPromptText("Server address");
        address.setPrefWidth(250);

        TextField port = new TextField();
        port.textProperty().bindBidirectional(model.portProperty());
        port.setPromptText("Port");
        port.setPrefWidth(250);

        Label error = new Label();
        error.textProperty().bind(model.errorProperty());
        error.setTextFill(Color.RED);

        Button loginButton = new Button("Login");
        loginButton.setPrefWidth(180);
        loginButton.setOnAction(_ -> login.run());

        Button exitButton = new Button("Main Menu");
        exitButton.setPrefWidth(180);
        exitButton.setOnAction(_ -> exit.run());

        VBox layout = new VBox(15, title, username, address, port, error, loginButton, exitButton);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40));
        layout.setMaxWidth(450);

        setAlignment(Pos.CENTER);
        getChildren().add(layout);
    }
}
