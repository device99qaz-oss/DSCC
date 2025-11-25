import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class EquationServer {
    public static void main(String[] args) {
        try {
            EquationServiceImpl obj = new EquationServiceImpl();

            Registry registry = LocateRegistry.createRegistry(7000);
            registry.rebind("EquationService", obj);

            System.out.println("✔ Equation Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

