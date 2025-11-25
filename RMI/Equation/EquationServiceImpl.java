import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class EquationServiceImpl extends UnicastRemoteObject implements EquationService {

    public EquationServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public int[] solveEquations(int a, int b) throws RemoteException {
        int sumSquare = (a + b) * (a + b);   // (a+b)^2
        int diffSquare = (a - b) * (a - b);  // (a-b)^2
        return new int[] { sumSquare, diffSquare };
    }
}

