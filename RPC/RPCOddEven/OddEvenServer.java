import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class OddEvenServer {
    public static void main(String[] args) {
        try {
            OddEvenImpl obj = new OddEvenImpl();

            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("OddEvenService", obj);

            System.out.println("✔ Odd/Even Server is running...");
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}

