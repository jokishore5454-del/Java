import java.util.ArrayList;
import java.util.Scanner;

public class RecursiveWarehouseBoxCounter {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q10();
        sc.close();
    }

    private static int calculateBoxes(int n) {
            if (n == 0) return 0;
            return n + calculateBoxes(n - 1);
        }

    private static void q10() {
            System.out.println("\nQ10 - RECURSIVE WAREHOUSE BOX COUNTER");
            System.out.print("Enter number of boxes: ");
            int n = sc.nextInt();
            System.out.println("Total Boxes: " + calculateBoxes(n));
        }
}
