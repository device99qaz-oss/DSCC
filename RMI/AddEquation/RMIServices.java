import java.rmi.Remote;
import java.rmi.RemoteException;

public interface RMIServices extends Remote {
    // Task 1: Addition
    public int addNumbers(int a, int b) throws RemoteException;

    // Task 2: Server date and time
    public String getDate() throws RemoteException;
    public String getTime() throws RemoteException;

    // Task 3: Equation solver (a+b)^2
    public int solveEquation(int a, int b) throws RemoteException;
}

