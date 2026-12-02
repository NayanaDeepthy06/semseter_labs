
import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    public static void main(String args[]) throws Exception {

        // Create ServerSocket on port number 4000
        ServerSocket ss = new ServerSocket(4000);

        // Create HashMap to store hostname and IP address
        HashMap<String, String> db = new HashMap<>();

        // Add hostname and corresponding IP address
        db.put("google.com", "191.256,345.09");
        db.put("yahoo.com", "192.256,345.09");
        db.put("netflix.com", "193.256,345.09");

        System.out.println("Name Server Started");

        // Continuously accept client requests
        while (true) {

            // Accept client connection
            Socket s = ss.accept();

            // Receive hostname from the client
            BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream()));

            // Send response back to the client
            PrintWriter out = new PrintWriter(
                s.getOutputStream(), true);

            // Read hostname sent by the client
            String hostName = in.readLine();

            // Search for the hostname in HashMap
            String ip = db.get(hostName);

            // Check whether hostname exists
            if (ip != null) {

                // Send corresponding IP address
                out.println(ip);

            } else {

                // Send error message if hostname is not found
                out.println("Host name not found");
            }

            // Close client connection
            s.close();
        }
    }
}
