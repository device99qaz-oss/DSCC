import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MultiplyServer {
    public static void main(String[] args) {
        try {
            MultiplyImpl obj = new MultiplyImpl();

            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("MultiplyService", obj);

            System.out.println("✔ Multiplication Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

