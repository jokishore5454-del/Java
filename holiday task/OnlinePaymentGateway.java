import java.util.ArrayList;
import java.util.Scanner;

public class OnlinePaymentGateway {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q16();
        sc.close();
    }

    private static class Payment {
            void processPayment(double amount) {
                System.out.println("Payment Processing");
            }
        }

    private static class UPIPayment extends Payment {
            @Override void processPayment(double amount) {
                double charge = amount * 0.01;
                double total = amount + charge;
                System.out.println("Payment Method: UPI");
                System.out.println("Transaction Amount: " + amount);
                System.out.println("Additional Charge: " + charge);
                System.out.println("Final Amount: " + total);
            }
        }

    private static class CardPayment extends Payment {
            @Override void processPayment(double amount) {
                double charge = amount * 0.02;
                double total = amount + charge;
                System.out.println("Payment Method: CARD");
                System.out.println("Transaction Amount: " + amount);
                System.out.println("Additional Charge: " + charge);
                System.out.println("Final Amount: " + total);
            }
        }

    private static void q16() {
            System.out.println("\nQ16 - ONLINE PAYMENT GATEWAY");
            System.out.print("Payment type (UPI/CARD): ");
            String type = sc.nextLine();
            System.out.print("Transaction amount: ");
            double amount = sc.nextDouble();

            Payment p;
            if (type.equalsIgnoreCase("UPI")) p = new UPIPayment();
            else p = new CardPayment();
            p.processPayment(amount);
        }
}
