import java.io.*;
import java.net.*;

public class UdpCalcServer {

    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(6000);
        byte[] receiveBuffer = new byte[1024];

        System.out.println("UDP Calculator Server started on port 6000");

        while (true) {
            DatagramPacket request = new DatagramPacket(receiveBuffer, receiveBuffer.length);
            socket.receive(request);

            String input = new String(request.getData(), 0, request.getLength());
            System.out.println("Client request: " + input);

            String[] parts = input.split(" ");
            double a = Double.parseDouble(parts[0]);
            String op = parts[1];
            double b = Double.parseDouble(parts[2]);

            double result = 0;
            switch (op) {
                case "+": result = a + b; break;
                case "-": result = a - b; break;
                case "*": result = a * b; break;
                case "/": result = a / b; break;
                default: result = Double.NaN;
            }

            byte[] sendBuffer = String.valueOf(result).getBytes();
            DatagramPacket response = new DatagramPacket(
                sendBuffer, sendBuffer.length,
                request.getAddress(), request.getPort()
            );
            socket.send(response);
        }
    }
}

