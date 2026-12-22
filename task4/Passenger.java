class Passengers{
    String name;
    int weight;
    String travelClass;

    Passengers(String name) {
        this.name = name;
        this.weight = 15;
        this.travelClass = "Economy";
    }
    Passengers(String name, int weight) {
        this.name = name;
        this.weight = weight;
        this.travelClass = "Economy";
    }

    Passengers(String name, int weight, String travelClass) {
        this.name = name;
        this.weight = weight;
        this.travelClass = travelClass;
    }

    int calculateFee() {
        int freeWeight;
        int rate;

        if (travelClass.equalsIgnoreCase("Economy")) {
            freeWeight = 15;
            rate = 200;
        } else {
            freeWeight = 25;
            rate = 100;
        }

        if (weight > freeWeight) {
            return (weight - freeWeight) * rate;
        }

        return 0;
    }
}

public class Passenger {
    public static void main(String[] args) {

        Passengers p1 = new Passengers("Arun");
        Passengers p2 = new Passengers("Meera", 20);
        Passengers p3 = new Passengers("Ravi", 30, "Business");

        System.out.println(p1.name + ": " + p1.calculateFee());
        System.out.println(p2.name + ": " + p2.calculateFee());
        System.out.println(p3.name + ": " + p3.calculateFee());
    }
}