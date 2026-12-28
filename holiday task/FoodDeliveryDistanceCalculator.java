import java.util.ArrayList;
import java.util.Scanner;

public class FoodDeliveryDistanceCalculator {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q7();
        sc.close();
    }

    private static int calculateDeliveryCharge(int distance) {
            if (distance <= 3) return distance * 20;
            if (distance <= 7) return 3 * 20 + (distance - 3) * 15;
            return 3 * 20 + 4 * 15 + (distance - 7) * 10;
        }

    private static void q7() {
            System.out.println("\nQ7 - FOOD DELIVERY DISTANCE CALCULATOR");
            System.out.print("Delivery distance in km: ");
            int distance = sc.nextInt();
            System.out.println("Delivery Charge: " + calculateDeliveryCharge(distance));
        }
}
