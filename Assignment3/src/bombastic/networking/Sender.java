package bombastic.networking;

import java.io.Serializable;

public class Sender implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String name;

    public Sender(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
