import java.io.*;
import java.net.*;

public class UdpCalcClient {

    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        InetAddress serverAddress = InetAddress.getByName("localhost");

        while (true) {
            System.out.print("Enter operation (e.g. 5 + 3): ");
            String msg = br.readLine();
            if (msg.equalsIgnoreCase("exit")) break;

            byte[] sendData = msg.getBytes();
            DatagramPacket request = new DatagramPacket(sendData, sendData.length, serverAddress, 6000);
            socket.send(request);

            byte[] buffer = new byte[1024];
            DatagramPacket response = new DatagramPacket(buffer, buffer.length);
            socket.receive(response);

            System.out.println("Result = " + new String(response.getData(), 0, response.getLength()));
        }
        socket.close();
    }
}

