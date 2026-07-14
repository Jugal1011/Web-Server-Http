import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    public void run() throws UnknownHostException, IOException {
        int port = 8010;
        InetAddress address = InetAddress.getByName("localhost");
        Socket socket = new Socket(address, port);
        System.out.println("Connection made from client -> '" + socket.getLocalSocketAddress() + "'");
        System.out.println("To server -> '" + socket.getRemoteSocketAddress() + "'");

        PrintWriter toServer = new PrintWriter(socket.getOutputStream(), true);
        toServer.println("Hello from client -> '" + socket.getLocalSocketAddress() + "'!");

        BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String serverMsg = fromServer.readLine();
        System.out.println("Server: " + serverMsg);
        
        socket.close();
        toServer.close();
        fromServer.close();
    }

    public static void main(String[] args) {
        try {
            Client client = new Client();
            client.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
