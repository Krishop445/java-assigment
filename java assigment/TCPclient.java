import java.io.*;
import java.net.*;

public class TCPclient {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 5050);
        PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        System.out.println("Connected to server.");
        String userInput = "Hello from Server";  
        output.println(userInput);
        String response = in.readLine();
        System.out.println("Server says: " + response);
        socket.close();
    }
}// "java TCPclient" to run in another powershell
