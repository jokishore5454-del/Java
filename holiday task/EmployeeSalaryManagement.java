import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeSalaryManagement {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q11();
        sc.close();
    }

    private static class SalaryEmployee {
            int id;
            String name;
            double basicSalary;
            double bonus;

            void acceptDetails(int id, String name, double basicSalary, double bonus) {
                this.id = id;
                this.name = name;
                this.basicSalary = basicSalary;
                this.bonus = bonus;
            }

            double calculateSalary() { return basicSalary + bonus; }

            void display() {
                System.out.println("Employee ID: " + id);
                System.out.println("Employee Name: " + name);
                System.out.println("Basic Salary: " + basicSalary);
                System.out.println("Bonus: " + bonus);
                System.out.println("Total Salary: " + calculateSalary());
            }
        }

    private static void q11() {
            System.out.println("\nQ11 - EMPLOYEE SALARY MANAGEMENT");
            SalaryEmployee e = new SalaryEmployee();
            System.out.print("Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Employee name: ");
            String name = sc.nextLine();
            System.out.print("Basic salary and bonus: ");
            double salary = sc.nextDouble();
            double bonus = sc.nextDouble();
            e.acceptDetails(id, name, salary, bonus);
            e.display();
        }
}
