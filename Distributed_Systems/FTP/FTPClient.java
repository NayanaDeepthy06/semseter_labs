import java.io.*;
import java.net.*;
import java.util.*;

public class FTPClient {
    public static void main(String[] args) throws Exception {

        // Connect to FTP Server running on localhost at port 5000
        Socket s = new Socket("localhost", 1000);

        // Used to receive messages from the server
        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        // Used to send messages to the server
        // true enables automatic flushing
        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        // Used to take input from the user
        Scanner sc = new Scanner(System.in);

        // -------- LOGIN --------

        // Get username from user and send it to server
        System.out.print("Username: ");
        out.println(sc.nextLine());

        // Get password from user and send it to server
        System.out.print("Password: ");
        out.println(sc.nextLine());

        // Check login response from server
        if (!in.readLine().equals("SUCCESS")) {
            System.out.println("Login Failed");
            s.close();
            return;  // Stop the program
        }

        System.out.println("Login Successful");

        // -------- MENU --------

        // Continuously display menu until user chooses Exit
        while (true) {

            System.out.println("\n1.List  2.Download  3.Upload  4.Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            // Consume the leftover newline after nextInt()
            sc.nextLine();

            // -------- OPTION 1: LIST FILES --------

            if (ch == 1) {

                // Send LIST request to server
                out.println("LIST");

                String msg;

                // Receive and display filenames until END is received
                while (!(msg = in.readLine()).equals("END"))
                    System.out.println(msg);

            }

            // -------- OPTION 2: DOWNLOAD FILE --------

            else if (ch == 2) {

                // Send DOWNLOAD request to server
                out.println("DOWNLOAD");

                // Get filename from user and send it to server
                System.out.print("Enter filename: ");
                out.println(sc.nextLine());

                // Receive file status from server
                String status = in.readLine();

                if (status.equals("FOUND")) {

                    // Get destination filename to save the downloaded file
                    System.out.print("Save as: ");
                    FileWriter fw = new FileWriter(sc.nextLine());

                    String msg;

                    // Receive file contents and write into local file
                    // Stop when END is received
                    while (!(msg = in.readLine()).equals("END"))
                        fw.write(msg + "\n");

                    fw.close();

                    System.out.println("Download Successful");

                } else {

                    // Read additional server response
                    in.readLine();

                    System.out.println("File Not Found");
                }
            }

            // -------- OPTION 3: UPLOAD FILE --------

            else if (ch == 3) {

                // Get local file path from user
                System.out.print("Enter file path: ");
                File f = new File(sc.nextLine());

                // Check whether the given file exists
                if (!f.isFile()) {
                    System.out.println("File Not Found");
                    continue;  // Return to menu
                }

                // Send UPLOAD request and filename to server
                out.println("UPLOAD");
                out.println(f.getName());

                // Open the local file for reading
                BufferedReader br = new BufferedReader(
                    new FileReader(f));

                String msg;

                // Read file line by line and send contents to server
                while ((msg = br.readLine()) != null)
                    out.println(msg);

                // Send END to indicate completion of upload
                out.println("END");

                br.close();

                // Receive upload confirmation from server
                System.out.println(in.readLine());

            }

            // -------- OPTION 4: EXIT --------

            else if (ch == 4) {

                // Send EXIT request to server
                out.println("EXIT");

                System.out.println("Disconnected");
                break;  // Exit the while loop
            }
        }

        // Close socket and scanner
        s.close();
        sc.close();
    }
}