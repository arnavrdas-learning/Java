import java.io.*;
import java.net.*;

public class TCPclient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);
            InputStream input = socket.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));
            String serverResponse = reader.readLine();
            System.out.println("Server says: " + serverResponse);
            socket.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}