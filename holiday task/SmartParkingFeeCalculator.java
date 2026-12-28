import java.util.ArrayList;
import java.util.Scanner;

public class SmartParkingFeeCalculator {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q5();
        sc.close();
    }

    private static int calculateParkingFee(int hours) {
            if (hours <= 2) return hours * 20;
            if (hours <= 5) return 2 * 20 + (hours - 2) * 15;
            return 2 * 20 + 3 * 15 + (hours - 5) * 10;
        }

    private static void q5() {
            System.out.println("\nQ5 - SMART PARKING FEE CALCULATOR");
            System.out.print("Parking hours: ");
            int hours = sc.nextInt();
            System.out.println("Parking Fee: " + calculateParkingFee(hours));
        }
}
