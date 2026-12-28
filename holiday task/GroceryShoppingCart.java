import java.util.ArrayList;
import java.util.Scanner;

public class GroceryShoppingCart {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q17();
        sc.close();
    }

    private static void q17() {
            System.out.println("\nQ17 - GROCERY SHOPPING CART");
            System.out.print("Number of products: ");
            int n = sc.nextInt();
            ArrayList<Integer> prices = new ArrayList<>();
            int total = 0;
            int highest = Integer.MIN_VALUE;
            int lowest = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                System.out.print("Price " + (i + 1) + ": ");
                int price = sc.nextInt();
                prices.add(price);
                total += price;
                if (price > highest) highest = price;
                if (price < lowest) lowest = price;
            }

            System.out.println("Product Prices: " + prices);
            System.out.println("Total Price: " + total);
            if (n > 0) {
                System.out.println("Highest Price: " + highest);
                System.out.println("Lowest Price: " + lowest);
            } else {
                System.out.println("No product prices entered.");
            }
        }
}
