import java.net.*;
import java.util.Scanner;

public class UDPClient {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("localhost");
            Scanner scanner = new Scanner(System.in);
            byte[] sendBuffer;
            byte[] receiveBuffer = new byte[1024];
            while (true) {
                System.out.print("Enter expression (or type 'exit' to quit): ");
                String expression = scanner.nextLine();
                if (expression.equalsIgnoreCase("exit")) {
                    break;
                }
                sendBuffer = expression.getBytes();
                DatagramPacket sendPacket = new DatagramPacket(sendBuffer,
                        sendBuffer.length, serverAddress, 5000);
                socket.send(sendPacket);
                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer,
                        receiveBuffer.length);
                socket.receive(receivePacket);
                String result = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Server: " + result);
            }
            socket.close();
            scanner.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}