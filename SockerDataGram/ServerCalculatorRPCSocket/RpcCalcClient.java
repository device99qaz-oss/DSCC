import java.io.*;
import java.net.*;

public class RpcCalcClient {

    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 8000)) {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));

            // Print server welcome messages
            System.out.println(in.readLine());
            System.out.println(in.readLine());

            String line;

            while (true) {
                System.out.print("Enter expression: ");
                line = keyboard.readLine();

                if (line.equalsIgnoreCase("exit")) break;

                out.println(line);

                // Receive RPC result
                System.out.println(in.readLine());
            }

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}

