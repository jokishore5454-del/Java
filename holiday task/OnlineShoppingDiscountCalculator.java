import java.util.ArrayList;
import java.util.Scanner;

public class OnlineShoppingDiscountCalculator {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q2();
        sc.close();
    }

    private static void q2() {
            System.out.println("\nQ2 - ONLINE SHOPPING DISCOUNT CALCULATOR");
            System.out.print("Purchase amount: ");
            double amount = sc.nextDouble();
            System.out.print("Premium customer? (true/false): ");
            boolean premium = sc.nextBoolean();

            int discount;
            if (amount < 1000) discount = 0;
            else if (amount < 5000) discount = 10;
            else if (amount < 10000) discount = 20;
            else discount = 30;

            double finalAmount = amount - (amount * discount / 100);
            int premiumDiscount = 0;
            if (premium) {
                premiumDiscount = 5;
                finalAmount -= finalAmount * 5 / 100;
            }

            System.out.println("Purchase Amount: " + amount);
            System.out.println("Discount: " + discount + "%");
            System.out.println("Premium Discount: " + premiumDiscount + "%");
            System.out.println("Final Amount: " + finalAmount);
        }
}
