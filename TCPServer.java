import java.io.*;
import java.net.*;

public class TCPServer {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server: Waiting for client...");

            Socket socket = serverSocket.accept();
            System.out.println("Server: Client connected.");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            out.println("Hello from Server");

            String clientMessage = in.readLine();
            System.out.println("Server received: " + clientMessage);

            in.close();
            out.close();
            socket.close();
            serverSocket.close();
            System.out.println("Server: Connection closed.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
