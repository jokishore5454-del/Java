import java.util.ArrayList;
import java.util.Scanner;

public class RecursiveLoanPaymentCalculator {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q9();
        sc.close();
    }

    private static int calculateTotal(int payment, int months) {
            if (months == 0) return 0;
            return payment + calculateTotal(payment, months - 1);
        }

    private static void q9() {
            System.out.println("\nQ9 - RECURSIVE LOAN PAYMENT CALCULATOR");
            System.out.print("Monthly payment: ");
            int payment = sc.nextInt();
            System.out.print("Number of months: ");
            int months = sc.nextInt();
            System.out.println("Total Payment: " + calculateTotal(payment, months));
        }
}
