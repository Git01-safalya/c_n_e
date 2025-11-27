import java.io.*;
import java.net.*;

public class TCPClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Client: Connected to server.");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String serverMessage = in.readLine();
            System.out.println("Client received: " + serverMessage);

            out.println("Hello from Client");

            in.close();
            out.close();
            socket.close();
            System.out.println("Client: Connection closed.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}