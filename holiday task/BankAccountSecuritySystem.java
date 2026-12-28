import java.util.ArrayList;
import java.util.Scanner;

public class BankAccountSecuritySystem {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q12();
        sc.close();
    }

    private static class BankAccount {
            private int accountNumber;
            private String holderName;
            private double balance;

            BankAccount(int accountNumber, String holderName, double balance) {
                this.accountNumber = accountNumber;
                this.holderName = holderName;
                this.balance = balance;
            }

            void deposit(double amount) {
                if (amount > 0) {
                    balance += amount;
                    System.out.println("Deposit Successful");
                } else System.out.println("Invalid Deposit Amount");
            }

            void withdraw(double amount) {
                if (amount <= 0) System.out.println("Invalid Withdrawal Amount");
                else if (amount > balance) System.out.println("Insufficient Balance");
                else {
                    balance -= amount;
                    System.out.println("Withdrawal Successful");
                }
            }

            double getBalance() { return balance; }

            void displayDetails() {
                System.out.println("Account Holder: " + holderName);
                System.out.println("Final Balance: " + getBalance());
            }
        }

    private static void q12() {
            System.out.println("\nQ12 - BANK ACCOUNT SECURITY SYSTEM");
            System.out.print("Account number: ");
            int number = sc.nextInt();
            sc.nextLine();
            System.out.print("Account holder name: ");
            String name = sc.nextLine();
            System.out.print("Initial balance, deposit, withdrawal: ");
            double balance = sc.nextDouble();
            double deposit = sc.nextDouble();
            double withdrawal = sc.nextDouble();

            BankAccount account = new BankAccount(number, name, balance);
            account.deposit(deposit);
            account.withdraw(withdrawal);
            account.displayDetails();
        }
}
