import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try {
            // Connect to the server at localhost on port 12345
            Socket socket = new Socket("localhost", 12345);
            System.out.println("Connected to server.");

            // Input and output streams for communication with the server
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));

            // Chat loop
            String serverMessage, clientMessage;
            while (true) {
                // Get the message from the user
                System.out.print("Client: ");
                clientMessage = userInput.readLine();
                output.println(clientMessage);

                if (clientMessage.equalsIgnoreCase("bye")) {
                    System.out.println("Client disconnected.");
                    break;
                }

                // Read and display the server's response
                serverMessage = input.readLine();
                if (serverMessage != null) {
                    System.out.println("Server: " + serverMessage);
                }
            }

            // Close resources
            input.close();
            output.close();
            userInput.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}