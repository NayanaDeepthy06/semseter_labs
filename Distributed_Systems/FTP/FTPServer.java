
import java.io.*;
import java.net.*;

public class FTPServer {
    public static void main(String[] args) throws Exception {

        // Create server socket on port number 5000
        ServerSocket ss = new ServerSocket(1000);

        // Create a folder to store uploaded files
        File folder = new File("server_files");
        folder.mkdir();

        System.out.println("FTP Server Started");

        // Accept client connection
        Socket s = ss.accept();

        // Receive data from the client
        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        // Send data to the client
        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        // Receive username and password from client
        String user = in.readLine();
        String pass = in.readLine();

        // Check login credentials
        if (!user.equals("admin") || !pass.equals("1234")) {

            // Send login failure message
            out.println("FAIL");

            // Close connections and terminate program
            s.close();
            ss.close();
            return;
        }

        // Send login success message
        out.println("SUCCESS");
        System.out.println("Login Successful");

        String cmd;

        // Continuously receive commands from client
        while ((cmd = in.readLine()) != null) {

            // LIST operation: Display available files
            if (cmd.equals("LIST")) {

                // Get all files inside server_files folder
                for (File f : folder.listFiles()) {

                    // Send only file names to client
                    if (f.isFile())
                        out.println(f.getName());
                }

                // Indicate end of file listing
                out.println("END");

            // UPLOAD operation: Receive file from client
            } else if (cmd.equals("UPLOAD")) {

                // Read file name and extract only its name
                String name = new File(in.readLine()).getName();

                // Create file inside server_files folder
                FileWriter fw = new FileWriter(
                    new File(folder, name));

                String line;

                // Receive file content until END is received
                while (!(line = in.readLine()).equals("END")) {

                    // Write received content into the file
                    fw.write(line + "\n");
                }

                // Close file writer
                fw.close();

                // Send upload confirmation to client
                out.println("Upload Successful");

            // DOWNLOAD operation: Send file to client
            } else if (cmd.equals("DOWNLOAD")) {

                // Receive file name from client
                String name = new File(in.readLine()).getName();

                // Locate requested file inside server_files folder
                File f = new File(folder, name);

                // Check whether the file exists
                if (f.isFile()) {

                    // Inform client that file is available
                    out.println("FOUND");

                    // Open file for reading
                    BufferedReader br = new BufferedReader(
                        new FileReader(f));

                    String line;

                    // Read file content line by line
                    while ((line = br.readLine()) != null) {

                        // Send each line to client
                        out.println(line);
                    }

                    // Close file reader
                    br.close();

                } else {

                    // Inform client that file does not exist
                    out.println("NOTFOUND");
                }

                // Indicate end of file transfer
                out.println("END");

            // EXIT operation: Terminate communication
            } else if (cmd.equals("EXIT")) {

                // Exit the command-processing loop
                break;
            }
        }

        // Close client socket and server socket
        s.close();
        ss.close();

        System.out.println("Connection Closed");
    }
}
