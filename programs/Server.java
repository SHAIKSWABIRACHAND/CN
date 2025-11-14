import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(8080)) {
            System.out.println("Server started. Waiting for client connection...");
            try (Socket clientSocket = serverSocket.accept()) {
                System.out.println("Client connected.");

                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

                BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));
                String clientMsg, serverMsg;

                while (true) {
                    clientMsg = in.readLine();
                    if (clientMsg == null || clientMsg.equalsIgnoreCase("bye")) {
                        System.out.println("Client disconnected.");
                        break;
                    }
                    System.out.println("Client: " + clientMsg);

                    System.out.print("Server: ");
                    serverMsg = userInput.readLine();
                    out.println(serverMsg);
                    if (serverMsg.equalsIgnoreCase("bye")) {
                        System.out.println("Server ended the chat.");
                        break;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
