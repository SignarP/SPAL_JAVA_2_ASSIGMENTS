package bombastic.networking;

import java.io.Serializable;

public class Message implements Serializable {
    private static final long serialVersionUID = 1L;

    private final MessageType type;
    private final String payload;
    private final Sender sender;

    public Message(MessageType type, String payload, Sender sender) {
        this.type = type;
        this.payload = payload;
        this.sender = sender;
    }

    public MessageType getType() {
        return type;
    }

    public String getPayload() {
        return payload;
    }

    public Sender getSender() {
        return sender;
    }
}
