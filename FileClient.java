import java.io.*;
import java.net.*;

public class FileClient {
    public static void main(String[] args) throws IOException {
        // 1. Connect to server at localhost:5000
        Socket socket = new Socket("localhost", 5000);
        System.out.println("Connected to server!");

        // 2. Input stream to receive file data
        InputStream is = socket.getInputStream();

        // 3. Create file output stream to save file
        FileOutputStream fos = new FileOutputStream("received.txt");
        BufferedOutputStream bos = new BufferedOutputStream(fos);

        byte[] buffer = new byte[4096];
        int bytesRead;

        // 4. Read file data from server and write to new file
        while ((bytesRead = is.read(buffer)) != -1) {
            bos.write(buffer, 0, bytesRead);
        }

        System.out.println("File received successfully!");

        // 5. Close resources
        bos.close();
        is.close();
        socket.close();
    }
}
