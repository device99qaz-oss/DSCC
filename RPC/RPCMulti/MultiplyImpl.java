import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class MultiplyImpl extends UnicastRemoteObject implements Multiply {

    public MultiplyImpl() throws RemoteException {
        super();
    }

    @Override
    public int multiply(int a, int b) throws RemoteException {
        return a * b;
    }
}

