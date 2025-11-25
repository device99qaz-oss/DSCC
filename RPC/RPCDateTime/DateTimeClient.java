import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class DateTimeClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            DateTime dt = (DateTime) registry.lookup("DateTimeService");

            System.out.println("Current Date: " + dt.date());
            System.out.println("Current Time: " + dt.time());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

