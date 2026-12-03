
import java.io.*;
import java.net.*;
import java.util.*;

public class ChatClient {

    public static void main(String[] args) throws Exception {

        // Connect to Chat Server running on localhost at port 5000
        Socket s = new Socket("localhost", 4000);

        System.out.println("Connected to Chat Server");

        // Receive messages from the server
        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        // Send messages to the server
        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        // Create a separate thread to receive messages continuously
        Thread t = new Thread(() -> {
            try {
                String msg;

                // Read messages from server until connection closes
                while ((msg = in.readLine()) != null) {

                    // Display received message
                    System.out.println("Received: " + msg);
                }

            } catch (Exception e) {

                // Display message if connection is closed
                System.out.println("Connection Closed");
            }
        });

        // Start the receiving thread
        t.start();

        // Create Scanner to accept messages from keyboard
        Scanner sc = new Scanner(System.in);

        System.out.println("Type message (exit to quit):");

        // Continuously read and send user messages
        while (true) {

            // Read message entered by the user
            String msg = sc.nextLine();

            // Check whether user wants to exit
            if (msg.equalsIgnoreCase("exit")) {
                break;
            }

            // Send message to the server
            out.println(msg);
        }

        // Close socket connection
        s.close();

        // Close Scanner
        sc.close();
    }
}
