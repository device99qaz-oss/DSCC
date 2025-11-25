import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class EquationClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 7000);
            EquationService service = (EquationService) registry.lookup("EquationService");

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter value of a: ");
            int a = sc.nextInt();

            System.out.print("Enter value of b: ");
            int b = sc.nextInt();

            int[] results = service.solveEquations(a, b);

            System.out.println("\nResults:");
            System.out.println("(a+b)^2 = " + results[0]);
            System.out.println("(a-b)^2 = " + results[1]);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

