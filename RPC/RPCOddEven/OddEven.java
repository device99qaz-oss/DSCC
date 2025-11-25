import java.rmi.Remote;
import java.rmi.RemoteException;

public interface OddEven extends Remote {
    public String checkOddEven(int n) throws RemoteException;
}

