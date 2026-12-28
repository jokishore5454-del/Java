import java.util.ArrayList;
import java.util.Scanner;

public class SmartElectricityBillingSystem {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q1();
        sc.close();
    }

    private static void q1() {
            System.out.println("\nQ1 - SMART ELECTRICITY BILLING SYSTEM");
            System.out.print("Customer name: ");
            String name = sc.nextLine();
            System.out.print("Units consumed: ");
            int units = sc.nextInt();

            double bill = 50;
            if (units <= 100) {
                bill += units * 2;
            } else if (units <= 200) {
                bill += 100 * 2 + (units - 100) * 3;
            } else {
                bill += 100 * 2 + 100 * 3 + (units - 200) * 5;
            }

            System.out.println("Customer Name: " + name);
            System.out.println("Units Consumed: " + units);
            System.out.println("Total Bill: " + bill);
        }
}
