import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class TimeAddClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            TimeAdd t = (TimeAdd) registry.lookup("TimeAddService");

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first time (hours minutes): ");
            int h1 = sc.nextInt();
            int m1 = sc.nextInt();

            System.out.print("Enter second time (hours minutes): ");
            int h2 = sc.nextInt();
            int m2 = sc.nextInt();

            int[] result = t.addTime(h1, m1, h2, m2);

            int hours = result[0];
            int minutes = result[1];

            int totalMinutes = hours * 60 + minutes;

            System.out.println("\n----- RESULT -----");
            System.out.println("In Hours Format : " + String.format("%02d:%02d Hours", hours, minutes));
            System.out.println("In Minutes      : " + totalMinutes + " Minutes");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

