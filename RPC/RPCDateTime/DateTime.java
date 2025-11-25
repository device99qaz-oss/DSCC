import java.rmi.Remote;
import java.rmi.RemoteException;

public interface DateTime extends Remote {
    public String date() throws RemoteException;
    public String time() throws RemoteException;
}

