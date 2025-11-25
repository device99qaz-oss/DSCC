package server;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import shared.Addition;

public class AdditionImpl extends UnicastRemoteObject implements Addition {
    public AdditionImpl() throws RemoteException {
        super();
    }

    @Override
    public int add(int a, int b) throws RemoteException {
        return a + b;
    }
}

