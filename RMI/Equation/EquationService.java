import java.rmi.Remote;
import java.rmi.RemoteException;

public interface EquationService extends Remote {
    // Returns an array: [ (a+b)^2 , (a-b)^2 ]
    public int[] solveEquations(int a, int b) throws RemoteException;
}

