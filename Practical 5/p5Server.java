import java.io.*;
import java.net.*;

public class p5Server {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server is waiting for connection...");
            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");
            // The file you want to send
            File file = new File("sample.txt"); // Make sure sample.txt exists in Server folder
            FileInputStream fileInputStream = new FileInputStream(file);
            BufferedInputStream bis = new BufferedInputStream(fileInputStream);
            OutputStream outputStream = socket.getOutputStream();
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = bis.read(buffer, 0, buffer.length)) > 0) {
                outputStream.write(buffer, 0, bytesRead);
            }
            System.out.println("File Sent Successfully!");
            bis.close();
            socket.close();
            serverSocket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}