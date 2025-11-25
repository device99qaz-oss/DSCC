import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class RMIClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            RMIServices services = (RMIServices) registry.lookup("RMIServices");

            Scanner sc = new Scanner(System.in);

            System.out.println("---- Task 1: Addition ----");
            System.out.print("Enter first number: ");
            int a1 = sc.nextInt();
            System.out.print("Enter second number: ");
            int b1 = sc.nextInt();
            int sum = services.addNumbers(a1, b1);
            System.out.println("Sum = " + sum);

            System.out.println("\n---- Task 2: Server Date & Time ----");
            System.out.println("Server Date: " + services.getDate());
            System.out.println("Server Time: " + services.getTime());

            System.out.println("\n---- Task 3: Equation Solver (a+b)^2 ----");
            System.out.print("Enter value of a: ");
            int a = sc.nextInt();
            System.out.print("Enter value of b: ");
            int b = sc.nextInt();
            int eqResult = services.solveEquation(a, b);
            System.out.println("Result of (a+b)^2 = " + eqResult);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

