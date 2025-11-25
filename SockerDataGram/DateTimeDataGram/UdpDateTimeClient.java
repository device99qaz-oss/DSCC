import java.net.*;
import java.io.*;

public class UdpDateTimeClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        InetAddress serverAddress = InetAddress.getByName("localhost");

        System.out.println("Enter command (date / time / datetime). Type exit to quit.");
        
        while (true) {
            System.out.print("Command: ");
            String cmd = br.readLine();

            if (cmd.equalsIgnoreCase("exit")) break;

            byte[] sendData = cmd.getBytes();

            DatagramPacket request = new DatagramPacket(sendData, sendData.length, serverAddress, 7000);
            socket.send(request);

            byte[] buffer = new byte[1024];
            DatagramPacket response = new DatagramPacket(buffer, buffer.length);
            socket.receive(response);

            String reply = new String(response.getData(), 0, response.getLength());
            System.out.println("Server Response: " + reply);
        }
        socket.close();
    }
}

