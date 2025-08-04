package ThreadPool;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    private final ExecutorService threadPool;
    public Server(int poolSize) {
        this.threadPool = Executors.newFixedThreadPool(poolSize);
    }
    public void handleClient(Socket clienSocket){
        try {
            PrintWriter toClientSocket = new PrintWriter(clienSocket.getOutputStream(), true);
            toClientSocket.println("Welcome to the server!"+ clienSocket.getLocalSocketAddress());
        } catch (IOException e) {
            // TODO: handle exception
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        int PORT = 8080;
        int poolSize = 10; // Define the size of the thread pool
        Server server = new Server(poolSize);
        try {
            ServerSocket serverSocket = new ServerSocket(PORT);
            serverSocket.setSoTimeout(700000);
            System.out.println("Server is running on port " + PORT);
            while (true) {
                Socket clienSocket = serverSocket.accept();
                System.out.println("Client connected: " + clienSocket.getRemoteSocketAddress());
                server.threadPool.execute(() -> server.handleClient(clienSocket));
            }
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
    }
}
