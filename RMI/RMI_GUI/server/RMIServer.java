package server;
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import shared.Addition;

public class RMIServer {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099); // start registry
            Addition add = new AdditionImpl();
            Naming.rebind("rmi://localhost:1099/AddService", add);
            System.out.println("Addition RMI Server running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

