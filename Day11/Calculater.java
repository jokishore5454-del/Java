class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public double add(int a, double b) {
        return a + b;
    }
    public int Sub(int a, int b) {
        return a - b;
    }

    public double Sub(double a, double b) {
        return a - b;
    }

    public double Sub(int a, double b) {
        return a - b;
    }
    public int Multi(int a, int b) {
        return a * b;
    }

    public double Multi(double a, double b) {
        return a * b;
    }

    public double Multi(int a, double b) {
        return a * b;
    }
}
public class Calculater {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.add(5, 10));
        System.out.println(calc.Sub(5.5, 10.5));
        System.out.println(calc.Multi(5, 10.5));
    }
}
 