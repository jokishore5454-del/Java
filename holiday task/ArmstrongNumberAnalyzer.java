import java.util.ArrayList;
import java.util.Scanner;

public class ArmstrongNumberAnalyzer {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q8();
        sc.close();
    }

    private static boolean isArmstrong(int number) {
            int original = number;
            int temp = number;
            int digits = (number == 0) ? 1 : 0;
            int sum = 0;

            while (temp > 0) {
                digits++;
                temp /= 10;
            }

            temp = number;
            while (temp > 0) {
                int digit = temp % 10;
                sum += (int) Math.pow(digit, digits);
                temp /= 10;
            }
            return sum == original;
        }

    private static void q8() {
            System.out.println("\nQ8 - ARMSTRONG NUMBER CHECKER");
            System.out.print("Enter a number: ");
            int number = sc.nextInt();
            if (isArmstrong(number))
                System.out.println(number + " is an Armstrong Number");
            else
                System.out.println(number + " is Not an Armstrong Number");
        }
}
