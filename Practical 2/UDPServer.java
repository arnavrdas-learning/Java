import java.net.*;

public class UDPServer {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket(5000);
            byte[] receiveBuffer = new byte[1024];
            byte[] sendBuffer;
            System.out.println("Server is running...");
            while (true) {
                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer,
                        receiveBuffer.length);
                socket.receive(receivePacket);
                String expression = new String(receivePacket.getData(), 0,
                        receivePacket.getLength());
                System.out.println("Received Expression: " + expression);
                String result;
                try {
                    // Basic evaluation: supports +, -, *, /
                    String[] tokens = expression.split(" ");
                    if (tokens.length != 3) {
                        result = "Invalid Expression!";
                    } else {
                        int num1 = Integer.parseInt(tokens[0]);
                        String operator = tokens[1];
                        int num2 = Integer.parseInt(tokens[2]);
                        int res = 0;
                        switch (operator) {
                            case "+":
                                res = num1 + num2;
                                break;
                            case "-":
                                res = num1 - num2;
                                break;
                            case "*":
                                res = num1 * num2;
                                break;
                            case "/":
                                res = num1 / num2;
                                break;
                            default:
                                result = "Invalid Operator!";
                                sendBuffer = result.getBytes();
                                socket.send(new DatagramPacket(sendBuffer, sendBuffer.length,
                                        receivePacket.getAddress(), receivePacket.getPort()));
                                continue;
                        }
                        result = "Result = " + res;
                    }
                } catch (Exception e) {
                    result = "Invalid Expression!";
                }
                sendBuffer = result.getBytes();
                InetAddress clientAddress = receivePacket.getAddress();
                int clientPort = receivePacket.getPort();
                DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length,
                        clientAddress, clientPort);
                socket.send(sendPacket);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}