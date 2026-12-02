import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        try {
            // Set up server socket to listen on port 12345
            ServerSocket serverSocket = new ServerSocket(12345);
            System.out.println("Server started. Waiting for client...");

            // Wait for a client connection
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected.");

            // Input and output streams for communication with the client
            BufferedReader input = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter output = new PrintWriter(clientSocket.getOutputStream(), true);
            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));

            // Chat loop
            String clientMessage, serverMessage;
            while (true) {
                // Read the message from the client
                clientMessage = input.readLine();
                if (clientMessage != null && clientMessage.equalsIgnoreCase("bye")) {
                    System.out.println("Client disconnected.");
                    break;
                }
                System.out.println("Client: " + clientMessage);

                // Get the server's response
                System.out.print("Server: ");
                serverMessage = userInput.readLine();
                output.println(serverMessage);
                if (serverMessage.equalsIgnoreCase("bye")) {
                    System.out.println("Server disconnected.");
                    break;
                }
            }

            // Close resources
            input.close();
            output.close();
            userInput.close();
            clientSocket.close();
            serverSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}