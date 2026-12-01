package bombastic.menu.loginmenu;

import javafx.beans.property.SimpleStringProperty;

public class LoginMenuModel {
    private final SimpleStringProperty username = new SimpleStringProperty("");
    private final SimpleStringProperty address = new SimpleStringProperty("localhost");
    private final SimpleStringProperty port = new SimpleStringProperty("8888");
    private final SimpleStringProperty error = new SimpleStringProperty("");

    public SimpleStringProperty usernameProperty() {
        return username;
    }

    public SimpleStringProperty addressProperty() {
        return address;
    }

    public SimpleStringProperty portProperty() {
        return port;
    }

    public SimpleStringProperty errorProperty() {
        return error;
    }

    public void setError(String value) {
        error.set(value);
    }
}
