import java.io.*;
import java.net.*;

public class RpcDateTimeClient {

    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 9000)) {

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));

            // Print server welcome messages
            System.out.println(in.readLine());
            System.out.println(in.readLine());

            while (true) {
                System.out.print("Enter command (date/time/datetime or exit): ");
                String cmd = keyboard.readLine();

                if (cmd.equalsIgnoreCase("exit"))
                    break;

                out.println(cmd);

                String response = in.readLine();
                System.out.println("Server Response: " + response);
            }

        } catch (IOException e) {
            System.out.println("Client Error: " + e.getMessage());
        }
    }
}

