
import java.rmi.*;

// Declare a remote interface that extends Remote
public interface DateInterface extends Remote {

    // Declare a method to get the current date from the server
    // RemoteException handles remote communication errors
    String getDate() throws RemoteException;
}
