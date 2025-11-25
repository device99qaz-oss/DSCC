import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIServer {
    public static void main(String[] args) {
        try {
            RMIServicesImpl obj = new RMIServicesImpl();

            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("RMIServices", obj);

            System.out.println("✔ RMI Server is running with addition, date/time, and equation services.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

