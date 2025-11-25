import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorClient {
    public static void main(String[] args) {
        try {
            // Get registry
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // Lookup the remote object
            Calculator calc = (Calculator) registry.lookup("CalculatorService");

            System.out.println("ADD(10, 5) = " + calc.add(10, 5));
            System.out.println("SUB(10, 5) = " + calc.sub(10, 5));
            System.out.println("MUL(10, 5) = " + calc.mul(10, 5));
            System.out.println("DIV(10, 5) = " + calc.div(10, 5));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

