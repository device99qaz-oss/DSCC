import java.io.*;
import java.net.*;

public class RpcCalcServer {

    public static void main(String[] args) {
        int port = 8000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("RPC Calculator Server started on port " + port);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket);

                new Thread(new ClientHandler(clientSocket)).start();
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    // Handles each client independently
    static class ClientHandler implements Runnable {
        private Socket socket;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try {
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                out.println("Welcome to RPC Calculator Server!");
                out.println("Enter operations like: 5 + 3");

                String input;

                while ((input = in.readLine()) != null) {
                    System.out.println("Request received: " + input);

                    String result = process(input);
                    out.println("Result: " + result);
                }

            } catch (IOException e) {
                System.out.println("Client disconnected.");
            }
        }

        // The "RPC" logic
        private String process(String input) {
            try {
                String[] parts = input.trim().split(" ");
                double a = Double.parseDouble(parts[0]);
                String op = parts[1];
                double b = Double.parseDouble(parts[2]);

                double result = switch (op) {
                    case "+" -> a + b;
                    case "-" -> a - b;
                    case "*" -> a * b;
                    case "/" -> b != 0 ? a / b : Double.NaN;
                    default -> Double.NaN;
                };

                return String.valueOf(result);

            } catch (Exception e) {
                return "Invalid input. Use: number operator number";
            }
        }
    }
}

