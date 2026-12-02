import java.io.*;
import java.net.*;

public class p5Client {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);
            InputStream inputStream = socket.getInputStream();
            FileOutputStream fileOutputStream = new FileOutputStream("received.txt");
            BufferedOutputStream bos = new BufferedOutputStream(fileOutputStream);
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                bos.write(buffer, 0, bytesRead);
            }
            System.out.println("File received successfully!");
            bos.close();
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}