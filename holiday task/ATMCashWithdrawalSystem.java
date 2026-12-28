import java.util.ArrayList;
import java.util.Scanner;

public class ATMCashWithdrawalSystem {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q3();
        sc.close();
    }

    private static void q3() {
            System.out.println("\nQ3 - ATM CASH WITHDRAWAL SYSTEM");
            System.out.print("Account balance: ");
            int balance = sc.nextInt();
            System.out.print("Withdrawal amount: ");
            int withdrawal = sc.nextInt();

            if (withdrawal <= 0) {
                System.out.println("Invalid Withdrawal Amount");
            } else if (withdrawal % 100 != 0) {
                System.out.println("Amount Must Be Divisible By 100");
            } else if (withdrawal > balance) {
                System.out.println("Insufficient Balance");
            } else {
                balance -= withdrawal;
                System.out.println("Withdrawal Successful");
                System.out.println("Remaining Balance: " + balance);
            }
        }
}
