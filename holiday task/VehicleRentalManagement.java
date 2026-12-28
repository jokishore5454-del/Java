import java.util.ArrayList;
import java.util.Scanner;

public class VehicleRentalManagement {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        q14();
        sc.close();
    }

    private static class Vehicle {
            String number;
            String name;
            double price;

            Vehicle(String number, String name, double price) {
                this.number = number;
                this.name = name;
                this.price = price;
            }

            double calculateRent(int days) { return price * days; }
        }

    private static class Car extends Vehicle {
            Car(String number, String name, double price) { super(number, name, price); }
            @Override double calculateRent(int days) { return price * days * 1.10; }
        }

    private static class Bike extends Vehicle {
            Bike(String number, String name, double price) { super(number, name, price); }
            @Override double calculateRent(int days) { return price * days * 1.05; }
        }

    private static void q14() {
            System.out.println("\nQ14 - VEHICLE RENTAL MANAGEMENT");
            System.out.print("Vehicle type (Car/Bike): ");
            String type = sc.nextLine();
            System.out.print("Vehicle number: ");
            String number = sc.nextLine();
            System.out.print("Vehicle name: ");
            String name = sc.nextLine();
            System.out.print("Daily price and rental days: ");
            double price = sc.nextDouble();
            int days = sc.nextInt();

            Vehicle v;
            if (type.equalsIgnoreCase("Car")) v = new Car(number, name, price);
            else v = new Bike(number, name, price);

            System.out.println("Vehicle Type: " + type);
            System.out.println("Vehicle Name: " + name);
            System.out.printf("Total Rent: %.1f%n", v.calculateRent(days));
        }
}
