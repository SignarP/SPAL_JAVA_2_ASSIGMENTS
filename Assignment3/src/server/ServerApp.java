package server;

public class ServerApp {
    public static void main(String[] args) {
        int port = 8888; 

        if (args.length > 0) {
            try {
                port = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("Invalid port number provided ('" + args[0] + "'). Falling back to default port " + port + ".");
            }
        }
        try {
            new Server().start(port);
        } catch (Exception exception) {
            System.err.println("Server failed to start on port " + port + ": " + exception.getMessage());
        }
    }
}