import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorServer {
    public static void main(String[] args) {
        try {
            // Create and export the remote object
            CalculatorImpl calc = new CalculatorImpl();

            // Create registry on port 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            // Bind the remote object in the registry
            registry.rebind("CalculatorService", calc);

            System.out.println("💡 Calculator Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

