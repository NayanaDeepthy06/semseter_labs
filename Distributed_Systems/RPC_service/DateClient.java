
import java.rmi.*;

// Declare the DateClient class
public class DateClient {
    public static void main(String[] args) throws Exception {

        // Look up the remote object registered as DateService
        // Connect to the RMI Registry running on localhost
        DateInterface obj = (DateInterface)
            Naming.lookup("rmi://localhost/DateService");

        // Call the remote getDate() method and display the result
        System.out.println("Date from Server: " + obj.getDate());
    }
}
