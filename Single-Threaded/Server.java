import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public void run() throws IOException {
        int port = 8010;
        ServerSocket serverSocket = new ServerSocket(port);
        serverSocket.setSoTimeout(20000);
        System.out.println("Server is listening on port " + port);
        while (true) {
            Socket acceptedConnection = serverSocket.accept();
            System.out.println("Connection accepted from client -> '" + acceptedConnection.getRemoteSocketAddress() + "'");
            
            PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream(), true);
            toClient.println("Hello from server!");
            
            BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptedConnection.getInputStream()));
            String clientMsg = fromClient.readLine();
            System.out.println("Client: " + clientMsg);
            
            acceptedConnection.close();
            toClient.close();
            fromClient.close();
        }
    }

    public static void main(String[] args) {
        try {
            Server server = new Server();
            server.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}