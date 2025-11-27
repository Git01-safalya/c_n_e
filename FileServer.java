import java.io.*;
import java.net.*;

public class FileServer {
    public static void main(String[] args) throws IOException {
        // 1. Create server socket on port 5000
        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("Server is ready, waiting for client...");

        // 2. Wait for client connection
        Socket socket = serverSocket.accept();
        System.out.println("Client connected!");

        // 3. File to send
        File file = new File("sample.txt"); // Make sure this file exists
        FileInputStream fis = new FileInputStream(file);
        BufferedInputStream bis = new BufferedInputStream(fis);

        // 4. Output stream to send data
        OutputStream os = socket.getOutputStream();

        byte[] buffer = new byte[4096];
        int bytesRead;

        // 5. Send file data in chunks
        while ((bytesRead = bis.read(buffer)) != -1) {
            os.write(buffer, 0, bytesRead);
        }

        System.out.println("File sent successfully!");

        // 6. Close resources
        bis.close();
        os.close();
        socket.close();
        serverSocket.close();
    }
}

