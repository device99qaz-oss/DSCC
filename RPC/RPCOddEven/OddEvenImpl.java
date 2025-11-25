import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class OddEvenImpl extends UnicastRemoteObject implements OddEven {

    public OddEvenImpl() throws RemoteException {
        super();
    }

    @Override
    public String checkOddEven(int n) throws RemoteException {
        if (n % 2 == 0)
            return "EVEN";
        else
            return "ODD";
    }
}

