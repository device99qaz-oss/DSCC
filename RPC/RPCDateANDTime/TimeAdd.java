import java.rmi.Remote;
import java.rmi.RemoteException;

public interface TimeAdd extends Remote {
    public int[] addTime(int h1, int m1, int h2, int m2) throws RemoteException;
}

