package SingleThread;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public void run() throws IOException {
        int PORT = 8080;
        ServerSocket serverSocket = new ServerSocket(PORT);
        serverSocket.setSoTimeout(10000);
        while (true) {
            try {
                System.out.println("server is running"+ PORT);
                Socket acceptedConnection =serverSocket.accept();
                System.out.println("client connected: " + acceptedConnection.getRemoteSocketAddress());
                PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream(), true);
                BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptedConnection.getInputStream()));
                toClient.println("Welcome to the server!");
                toClient.close();
                fromClient.close();
                acceptedConnection.close();
            } catch (IOException ex) {
                ex.printStackTrace();
                System.out.println("server is not running"+ PORT);
                // TODO: handle exception
            }
            
        }
    }


    public static void main(String[] args) {
        Server server = new Server();
        try {
            server.run();
        } catch (Exception e) {
            e.getStackTrace();
        }
        
    }
}
