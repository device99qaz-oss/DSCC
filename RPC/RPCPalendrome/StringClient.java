import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class StringClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            StringService ss = (StringService) registry.lookup("StringService");

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a string: ");
            String input = sc.nextLine();

            String reversed = ss.reverseString(input);

            System.out.println("Reversed String: " + reversed);

            // Check palindrome on client side
            if (input.equalsIgnoreCase(reversed)) {
                System.out.println("Result: The string IS a palindrome.");
            } else {
                System.out.println("Result: The string is NOT a palindrome.");
            }

        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}

