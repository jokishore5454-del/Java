import java.util.ArrayList;
import java.util.Scanner;

public class DigitalWalletTransactionAnalyzer {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q6();
        sc.close();
    }

    private static void q6() {
            System.out.println("\nQ6 - DIGITAL WALLET TRANSACTION ANALYZER");
            System.out.print("Number of transactions: ");
            int n = sc.nextInt();
            int deposits = 0;
            int withdrawals = 0;

            for (int i = 0; i < n; i++) {
                System.out.print("Transaction " + (i + 1) + " (+deposit / -withdrawal): ");
                int amount = sc.nextInt();
                if (amount > 0) deposits += amount;
                else withdrawals += Math.abs(amount);
            }

            System.out.println("Total Deposits: " + deposits);
            System.out.println("Total Withdrawals: " + withdrawals);
            System.out.println("Net Amount: " + (deposits - withdrawals));
        }
}
