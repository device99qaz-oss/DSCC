import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class TimeAddImpl extends UnicastRemoteObject implements TimeAdd {

    public TimeAddImpl() throws RemoteException {
        super();
    }

    @Override
    public int[] addTime(int h1, int m1, int h2, int m2) throws RemoteException {

        int totalMinutes = m1 + m2;
        int totalHours = h1 + h2 + (totalMinutes / 60);
        int finalMinutes = totalMinutes % 60;

        return new int[] { totalHours, finalMinutes };
    }
}

