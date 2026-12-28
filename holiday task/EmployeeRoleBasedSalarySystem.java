import java.util.Scanner;

class Employee { int id; String name; double basicSalary;

    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    double calculateSalary() {
        return basicSalary;
    }

    String getRole() {
        return "Employee";
    }

}

class Developer extends Employee { Developer(int id, String name, double
salary) { super(id, name, salary); }

    @Override
    double calculateSalary() {
        return basicSalary * 1.20;
    }

    @Override
    String getRole() {
        return "Developer";
    }

}

class Manager extends Employee { Manager(int id, String name, double
salary) { super(id, name, salary); }

    @Override
    double calculateSalary() {
        return basicSalary * 1.40;
    }

    @Override
    String getRole() {
        return "Manager";
    }

}

public class EmployeeRoleBasedSalarySystem { public static void main(String[] args) { Scanner sc
= new Scanner(System.in);

        String type = sc.nextLine();
        int id = sc.nextInt();
        sc.nextLine();

        String name = sc.nextLine();
        double salary = sc.nextDouble();

        Employee e;

        if (type.equalsIgnoreCase("Developer")) {
            e = new Developer(id, name, salary);
        } else {
            e = new Manager(id, name, salary);
        }

        System.out.println("Employee Name: " + name);
        System.out.println("Role: " + e.getRole());
        System.out.printf("Total Salary: %.1f%n",
                e.calculateSalary());

        sc.close();
    }

}
