import java.io.*;
import java.net.*;

public class TCPserver {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(5050);
        System.out.println("Server started. Waiting for clients...");
        Socket socket = server.accept();
        System.out.println("Client connected!");
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        String message = in.readLine();
        System.out.println("Client says: " + message);
        out.println(message.toUpperCase());
        socket.close();
        server.close();
        System.out.println("Client disconnected.");
    }
}
