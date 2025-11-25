import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Multiply extends Remote {
    public int multiply(int a, int b) throws RemoteException;
}

