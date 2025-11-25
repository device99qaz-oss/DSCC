import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class MultiplyClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            Multiply mul = (Multiply) registry.lookup("MultiplyService");

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first number: ");
            int a = sc.nextInt();

            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            int result = mul.multiply(a, b);

            System.out.println("\nProduct = " + result);

            if (result > 250)
                System.out.println("Result is GREATER than 250");
            else
                System.out.println("Result is NOT greater than 250");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

