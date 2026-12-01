package bombastic.networking;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.function.Consumer;

public class ChatClient {
    private Socket socket;
    private ObjectOutputStream out;
    private volatile boolean connected;

    public void connect(String address, int port, String username,
                        Consumer<Message> messageHandler, Consumer<String> errorHandler) {
        new Thread(() -> {
            try {
                socket = new Socket(address, port);
                out = new ObjectOutputStream(socket.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
                connected = true;

                out.writeObject(new Message(MessageType.LOGIN, null, new Sender(username)));
                out.flush();

                while (connected) {
                    Message message = (Message) in.readObject();
                    messageHandler.accept(message);
                }
            } catch (IOException | ClassNotFoundException exception) {
                connected = false;
                errorHandler.accept("Could not connect: " + exception.getMessage());
            }
        }).start();
    }

    public synchronized void sendChat(String payload) {
        if (!connected || out == null) {
            return;
        }
        try {
            out.writeObject(new Message(MessageType.CHAT, payload, null));
            out.flush();
        } catch (IOException exception) {
            connected = false;
        }
    }

    public boolean isConnected() {
        return connected;
    }

    public void close() {
        connected = false;
        try {
            if (socket != null) {
                socket.close();
            }
        } catch (IOException exception) {
        }
    }
}
