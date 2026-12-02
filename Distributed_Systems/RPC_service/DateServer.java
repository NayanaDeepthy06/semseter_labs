
import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.*;
import java.util.*;

// Extend UnicastRemoteObject and implement the remote interface
public class DateServer extends UnicastRemoteObject
        implements DateInterface {

    // Constructor to initialize and export the remote object
    DateServer() throws RemoteException {
        super();  // Call parent class constructor
    }

    // Implement the getDate() method declared in DateInterface
    public String getDate() throws RemoteException {

        // Return current date and time as a String
        return new Date().toString();
    }

    public static void main(String[] args) throws Exception {

        // Create RMI Registry on port number 1099
        LocateRegistry.createRegistry(1099);

        // Create an object of DateServer
        DateServer obj = new DateServer();

        // Register the remote object with the name DateService
        Naming.rebind("DateService", obj);

        // Display server started message
        System.out.println("RPC Server Started...");
    }
}
