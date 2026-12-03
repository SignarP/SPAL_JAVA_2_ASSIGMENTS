package bombastic.networking;

import java.io.Serializable;

public class Sender implements Serializable {
    private final String name;

    public Sender(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
