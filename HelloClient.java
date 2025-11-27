import java.net.*;

public class HelloClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket clientSocket = new DatagramSocket();
        InetAddress serverAddr = InetAddress.getByName("localhost");

        // 1. Send message
        String msg = "Hello Server!";
        byte[] sendData = msg.getBytes();
        DatagramPacket sendPacket =
                new DatagramPacket(sendData, sendData.length,
                                   serverAddr, 5000);
        clientSocket.send(sendPacket);

        // 2. Receive reply
        byte[] receiveData = new byte[1024];
        DatagramPacket receivePacket =
                new DatagramPacket(receiveData, receiveData.length);
        clientSocket.receive(receivePacket);

        String reply = new String(receivePacket.getData(), 0,
                                  receivePacket.getLength());
        System.out.println("Server says: " + reply);

        clientSocket.close();
    }
}
