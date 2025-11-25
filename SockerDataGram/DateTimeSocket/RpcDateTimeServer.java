import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class RpcDateTimeServer {

    public static void main(String[] args) {
        int port = 9000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Date-Time RPC Server started on port " + port);

            while (true) {
                Socket client = serverSocket.accept();
                System.out.println("Client connected: " + client);

                new Thread(new ClientHandler(client)).start();
            }

        } catch (IOException e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }

    // Client Handler Thread
    static class ClientHandler implements Runnable {
        private Socket socket;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                out.println("Welcome to RPC Date-Time Server!");
                out.println("Use commands: date | time | datetime");

                String request;
                while ((request = in.readLine()) != null) {
                    System.out.println("Request received: " + request);

                    String response = processRequest(request.trim().toLowerCase());
                    out.println(response);
                }

            } catch (IOException e) {
                System.out.println("Client disconnected.");
            }
        }

        // The RPC Logic
        private String processRequest(String cmd) {
            Date now = new Date();

            return switch (cmd) {
                case "date" ->
                    new SimpleDateFormat("dd-MM-yyyy").format(now);

                case "time" ->
                    new SimpleDateFormat("HH:mm:ss").format(now);

                case "datetime" ->
                    new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(now);

                default -> "Invalid command. Use: date | time | datetime";
            };
        }
    }
}

