import java.io.*;
import java.net.*;
import java.util.Scanner;

public class p4Client {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);
            OutputStream output = socket.getOutputStream();
            PrintWriter writer = new PrintWriter(output, true);
            InputStream input = socket.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));
            Scanner scanner = new Scanner(System.in);
            String text;
            System.out.println("Type messages (type 'exit' to quit):");
            do {
                System.out.print("Enter string: ");
                text = scanner.nextLine();
                writer.println(text);
                if (!text.equalsIgnoreCase("exit")) {
                    String response = reader.readLine();
                    System.out.println("Server reversed: " + response);
                }
            } while (!text.equalsIgnoreCase("exit"));
            socket.close();
            scanner.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}