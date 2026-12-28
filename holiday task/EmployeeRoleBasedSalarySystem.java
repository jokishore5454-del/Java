import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeRoleBasedSalarySystem {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q15();
        sc.close();
    }

    private static class RoleEmployee {
            int id;
            String name;
            double basicSalary;

            RoleEmployee(int id, String name, double basicSalary) {
                this.id = id;
                this.name = name;
                this.basicSalary = basicSalary;
            }

            double calculateSalary() { return basicSalary; }
            String getRole() { return "Employee"; }
        }

    private static class Developer extends RoleEmployee {
            Developer(int id, String name, double salary) { super(id, name, salary); }
            @Override double calculateSalary() { return basicSalary * 1.20; }
            @Override String getRole() { return "Developer"; }
        }

    private static class Manager extends RoleEmployee {
            Manager(int id, String name, double salary) { super(id, name, salary); }
            @Override double calculateSalary() { return basicSalary * 1.40; }
            @Override String getRole() { return "Manager"; }
        }

    private static void q15() {
            System.out.println("\nQ15 - EMPLOYEE ROLE-BASED SALARY SYSTEM");
            System.out.print("Role (Developer/Manager): ");
            String type = sc.nextLine();
            System.out.print("Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Employee name: ");
            String name = sc.nextLine();
            System.out.print("Basic salary: ");
            double salary = sc.nextDouble();

            RoleEmployee e;
            if (type.equalsIgnoreCase("Developer")) e = new Developer(id, name, salary);
            else e = new Manager(id, name, salary);

            System.out.println("Employee Name: " + name);
            System.out.println("Role: " + e.getRole());
            System.out.printf("Total Salary: %.1f%n", e.calculateSalary());
        }
}
