import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class OddEvenClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            OddEven oe = (OddEven) registry.lookup("OddEvenService");

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a number: ");
            int n = sc.nextInt();

            String result = oe.checkOddEven(n);

            System.out.println("Server Response: " + result);

            if (result.equals("EVEN")) {
                System.out.println("\nMultiplication Table of " + n + ":");
                for (int i = 1; i <= 10; i++) {
                    System.out.println(n + " x " + i + " = " + (n * i));
                }
            } 
            else {
                System.out.println("No table is printed because the number is ODD.");
            }

        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}

