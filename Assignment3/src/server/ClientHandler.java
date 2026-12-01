package server;

import bombastic.networking.Message;
import bombastic.networking.MessageType;
import bombastic.networking.Sender;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private final Socket socket;
    private final Server server;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private String username;

    public ClientHandler(Socket socket, Server server) {
        this.socket = socket;
        this.server = server;
    }

    @Override
    public void run() {
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());

            Message login = (Message) in.readObject();
            if (login.getType() != MessageType.LOGIN
            || login.getSender() == null
            || login.getSender().getName().isBlank()) {
                send(new Message(MessageType.ACK, "Login denied", new Sender("Server")));
                return;
            }
            
            username = login.getSender().getName().trim();
            if (!server.addClient(this)) {
                send(new Message(MessageType.ACK, "Login denied", new Sender("Server")));
                return;
            }

            send(new Message(MessageType.ACK, "Welcome, " + username + "!", new Sender("Server")));
            server.broadcastUserList();

            while (!socket.isClosed()) {
                Message message = (Message) in.readObject();
                if (message.getType() == MessageType.CHAT) {
                    server.broadcast(new Message(
                            MessageType.CHAT,
                            message.getPayload(),
                            new Sender(username)));
                }
            }
        } catch (IOException | ClassNotFoundException exception) {
        } finally {
            server.removeClient(this);
            try {
                socket.close();
            } catch (IOException exception) {
            }
        }
    }

    public synchronized void send(Message message) {
        if (out == null) {
            return;
        }
        try {
            out.writeObject(message);
            out.flush();
            out.reset();
        } catch (IOException exception) {
        }
    }

    public String getUsername() {
        return username;
    }
}
