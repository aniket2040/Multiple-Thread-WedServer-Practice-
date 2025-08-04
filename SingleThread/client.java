package SingleThread;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class client {
    public void run() throws UnknownHostException, IOException {
        int PORT = 8080;
        InetAddress address =  InetAddress.getByName("Localhost");
        Socket clientSocket = new Socket(address, PORT);
        PrintWriter toClientSocket = new PrintWriter(clientSocket.getOutputStream(), true);
        BufferedReader fromClientSocket = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        toClientSocket.println("Hello Server!");
        String response = fromClientSocket.readLine();
        System.out.println("Server response: " + response);
        clientSocket.close();
    }
     public static void main(String[] args) {
        client client = new client();
        try {
            client.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
