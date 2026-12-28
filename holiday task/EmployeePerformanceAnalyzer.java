import java.util.ArrayList;
import java.util.Scanner;

public class EmployeePerformanceAnalyzer {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q4();
        sc.close();
    }

    private static void q4() {
            System.out.println("\nQ4 - EMPLOYEE PERFORMANCE ANALYZER");
            System.out.print("Enter three performance marks: ");
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();

            int total = a + b + c;
            double average = total / 3.0;
            String grade;
            if (a < 35 || b < 35 || c < 35) grade = "Fail";
            else if (average >= 90) grade = "A";
            else if (average >= 80) grade = "B";
            else if (average >= 70) grade = "C";
            else if (average >= 60) grade = "D";
            else grade = "Fail";

            System.out.println("Total: " + total);
            System.out.printf("Average: %.2f%n", average);
            System.out.println("Grade: " + grade);
        }
}
