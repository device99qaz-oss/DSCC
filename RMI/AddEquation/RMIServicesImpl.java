import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalDate;
import java.time.LocalTime;

public class RMIServicesImpl extends UnicastRemoteObject implements RMIServices {

    public RMIServicesImpl() throws RemoteException {
        super();
    }

    // Task 1: Addition
    @Override
    public int addNumbers(int a, int b) throws RemoteException {
        return a + b;
    }

    // Task 2: Date and Time
    @Override
    public String getDate() throws RemoteException {
        return LocalDate.now().toString();
    }

    @Override
    public String getTime() throws RemoteException {
        return LocalTime.now().withNano(0).toString();
    }

    // Task 3: Equation solver (a+b)^2 = a^2 + 2ab + b^2
    @Override
    public int solveEquation(int a, int b) throws RemoteException {
        return (a + b) * (a + b);
    }
}

