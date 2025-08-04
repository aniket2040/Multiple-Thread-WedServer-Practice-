package MultiThreaded;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        Client client = new Client();
        for (int i = 0; i < 100; i++) {
            try {
                Thread thread = new Thread(client.getRunnable());
                thread.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private Runnable getRunnable() {
        // TODO Auto-generated method stub
        return new Runnable() {
            @Override
            public void run() {
                // Client logic here
                int PORT = 8080;
                try {
                    InetAddress address = InetAddress.getByName("localhost");
                    Socket clientSocket = new Socket(address, PORT);
                    try {
                        PrintWriter toClientSocket = new PrintWriter(clientSocket.getOutputStream(), true);
                        BufferedReader fromClientSocket = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                        toClientSocket.println("Hello Server!" + clientSocket.getLocalSocketAddress());
                        String response = fromClientSocket.readLine();
                        System.out.println("Server response: " + response);
                    } finally {
                        clientSocket.close();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    // TODO: handle exception
                }
            }
        };
    }
    
}
