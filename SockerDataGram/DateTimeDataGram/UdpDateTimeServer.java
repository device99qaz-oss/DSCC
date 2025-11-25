import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class UdpDateTimeServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(7000);
        byte[] buffer = new byte[1024];

        System.out.println("Date-Time RPC Server started on port 7000...");

        while (true) {
            DatagramPacket request = new DatagramPacket(buffer, buffer.length);
            socket.receive(request);

            String cmd = new String(request.getData(), 0, request.getLength()).trim();
            System.out.println("Client request: " + cmd);

            String response;

            switch (cmd.toLowerCase()) {
                case "date":
                    response = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
                    break;

                case "time":
                    response = new SimpleDateFormat("HH:mm:ss").format(new Date());
                    break;

                case "datetime":
                    response = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date());
                    break;

                default:
                    response = "Invalid command. Use: date | time | datetime";
            }

            byte[] sendData = response.getBytes();

            DatagramPacket reply = new DatagramPacket(
                    sendData,
                    sendData.length,
                    request.getAddress(),
                    request.getPort()
            );

            socket.send(reply);
        }
    }
}

