import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class TimeAddServer {
    public static void main(String[] args) {
        try {
            TimeAddImpl obj = new TimeAddImpl();

            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("TimeAddService", obj);

            System.out.println("⏳ Time Addition Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

