package MultiThreaded;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class Server {
    public Consumer<Socket> getConsumer(){
        return (clientSocket) -> {
            try {
                PrintWriter toClientSocket = new PrintWriter(clientSocket.getOutputStream(), true);
                toClientSocket.println("Welcome to the server!");
                toClientSocket.close();
                clientSocket.close();
            } catch (Exception e) {
                // TODO: handle exception
                e.printStackTrace();
            }
        };
    }
    public static void main(String[] args) {
        int PORT = 8080;
        Server server = new Server();
        try {
            ServerSocket serverSocket = new ServerSocket(PORT);
            serverSocket.setSoTimeout(10000);
            System.out.println("Server is running on port " + PORT);
            while (true) {
                try {
                    Socket acceptedConnection = serverSocket.accept();
                    Thread thread = new Thread(()->server.getConsumer().accept(acceptedConnection));
                    thread.start();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
        
    }
}
