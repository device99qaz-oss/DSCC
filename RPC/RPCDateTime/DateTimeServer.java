import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class DateTimeServer {
    public static void main(String[] args) {
        try {
            DateTimeImpl dt = new DateTimeImpl();

            // Create RMI registry on default port 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            // Bind the remote object
            registry.rebind("DateTimeService", dt);

            System.out.println("⏳ DateTime Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

