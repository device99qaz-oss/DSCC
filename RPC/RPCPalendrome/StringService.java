import java.rmi.Remote;
import java.rmi.RemoteException;

public interface StringService extends Remote {
    public String reverseString(String input) throws RemoteException;
}

