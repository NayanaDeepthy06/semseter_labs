
import java.io.*;
import java.net.*;
import java.util.*;

public class Client {
    public static void main(String[] args) throws Exception {

        // Connect to server running on localhost at port 4000
        Socket s = new Socket("localhost", 4000);

        // Create Scanner to accept hostname from user
        Scanner sc = new Scanner(System.in);

        // Send hostname to the server
        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        // Receive response from the server
        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        // Ask user to enter hostname
        System.out.println("Enter the hostname:");

        // Read hostname entered by the user
        String hostName = sc.nextLine();

        // Send hostname to the server
        out.println(hostName);

        // Receive IP address or error message from server
        String response = in.readLine();

        // Display response received from server
        System.out.println("Response received from the server is: " + response);

        // Close socket connection
        s.close();

        // Close Scanner
        sc.close();
    }
}
