package Network;



import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class AuctionServer {
    private static int PORT=8080;
    public static void main(String[] args) {
        ServerSocket serverSocket = null;
        try {
            serverSocket = new ServerSocket(PORT);
            System.out.println("Waiting for the connect....");
            while (true) {
                Socket socketclient = serverSocket.accept();
                System.out.println("New client connects:" + socketclient.getInetAddress());
                ClientHandler handler = new ClientHandler(socketclient);
                Thread thread = new Thread(handler);
                thread.start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (serverSocket!= null){
                try {
                    serverSocket.close();
                } catch (IOException e){
                    e.printStackTrace();
                }
            }
        }
    }
}
