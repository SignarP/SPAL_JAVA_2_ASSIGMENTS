package server;

import bombastic.networking.Message;
import bombastic.networking.MessageType;
import bombastic.networking.Sender;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Server {
    private final Set<ClientHandler> clients = new HashSet<>();

    public void start(int port) throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server listening on port " + serverSocket.getLocalPort());

            while (true) {
                Socket socket = serverSocket.accept();
                Thread connection = new Thread(new ClientHandler(socket, this));
                connection.start();
            }
        }
    }

    public boolean addClient(ClientHandler handler) {
        synchronized (clients) {
            String username = handler.getUsername();
            if (username == null || username.isBlank()) {
                return false;
            }
            for (ClientHandler client : clients) {
                if (client.getUsername().equals(username)) {
                    return false;
                }
            }
            clients.add(handler);
            return true;
        }
    }

    public void removeClient(ClientHandler handler) {
        synchronized (clients) {
            if (!clients.remove(handler)) {
                return;
            }
        }
        broadcastUserList();
    }

    public void broadcast(Message message) {
        synchronized (clients) {
            for (ClientHandler client : clients) {
                client.send(message);
            }
        }
    }

    public void broadcastUserList() {
        List<String> usernames;
        synchronized (clients) {
            usernames = new ArrayList<>();
            for (ClientHandler client : clients) {
                usernames.add(client.getUsername());
            }
        }
        String payload = String.join(",", usernames);
        broadcast(new Message(MessageType.USER_LIST, payload, new Sender("Server")));
    }
}
