import java.io.*;
import java.net.*;

public class p4Server {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server is running...");
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client connected.");
                // Handle each client in a new thread
                new ClientHandler(socket).start();
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}

// ClientHandler class for multithreading
class ClientHandler extends Thread {
    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try {
            InputStream input = socket.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));
            OutputStream output = socket.getOutputStream();
            PrintWriter writer = new PrintWriter(output, true);
            String received;
            while ((received = reader.readLine()) != null) {
                System.out.println("Received from client: " + received);
                // Reverse the received string
                String reversed = new StringBuilder(received).reverse().toString();

                // Send back to client
                writer.println(reversed);
            }
            socket.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}