import java.net.*;

public class HelloServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket serverSocket = new DatagramSocket(5000);
        byte[] receiveData = new byte[1024];
        byte[] sendData;

        System.out.println("Server running...");

        // 1. Receive packet
        DatagramPacket receivePacket =
                new DatagramPacket(receiveData, receiveData.length);
        serverSocket.receive(receivePacket);

        String clientMsg = new String(receivePacket.getData(), 0,
                                      receivePacket.getLength());
        System.out.println("Client says: " + clientMsg);

        // 2. Prepare reply
        String reply = "Hello Client!";
        sendData = reply.getBytes();

        InetAddress clientAddr = receivePacket.getAddress();
        int clientPort = receivePacket.getPort();

        // 3. Send packet
        DatagramPacket sendPacket =
                new DatagramPacket(sendData, sendData.length,
                                   clientAddr, clientPort);
        serverSocket.send(sendPacket);

        serverSocket.close();
    }
}
