
import java.io.*;
import java.net.*;
import java.util.*;

public class Chat_Server{

    // Store PrintWriter objects of all connected clients
    static ArrayList<PrintWriter> clients = new ArrayList<>();

    public static void main(String[] args) throws Exception {

        // Create server socket on port number 5000
        ServerSocket ss = new ServerSocket(4000);

        System.out.println("Chat Server Started...");

        // Continuously accept new client connections
        while (true) {

            // Accept client connection
            Socket s = ss.accept();

            System.out.println("Client Connected");

            // Create output stream to send messages to the client
            PrintWriter out = new PrintWriter(
                s.getOutputStream(), true);

            // Add the connected client to the ArrayList
            clients.add(out);

            // Create a separate thread for each client
            Thread t = new Thread(() -> {
                try {

                    // Receive messages from the client
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(s.getInputStream()));

                    String msg;

                    // Read messages continuously until client disconnects
                    while ((msg = in.readLine()) != null) {

                        // Display received message on server
                        System.out.println("Message: " + msg);

                        // Synchronize access to the shared client list
                        synchronized (clients) {

                            // Send message to all connected clients
                            for (PrintWriter p : clients) {
                                p.println(msg);
                            }
                        }
                    }

                } catch (Exception e) {

                    // Display message when client disconnects
                    System.out.println("Client Disconnected");

                } finally {

                    // Remove disconnected client from the list
                    synchronized (clients) {
                        clients.remove(out);
                    }

                    // Close client socket
                    try {
                        s.close();
                    } catch (Exception e) {
                    }
                }
            });

            // Start the client thread
            t.start();
        }
    }
}
