class Smartphone{
    double price;

    public Smartphone(double price){
        this.price = price;
    }
    void calculateDiscount(){
        System.out.println("No discount available");
    }
}
class Samsung extends Smartphone{
    Samsung(double price){
        super(price);
    }
@Override
    void calculateDiscount() {
        double discount = price * 0.10;
        double finalPrice = price-discount;
        System.out.println("Samsungs26 Smartphone : ");
        System.out.println("Original Price: "+price);
        System.out.println("Discount: "+discount);
        System.out.println("Final Price: "+finalPrice);
    }
}
class Iphone extends Smartphone{
    Iphone(double price){
        super(price);
    }
@Override
    void calculateDiscount() {
        double discount = price * 0.10;
        double finalPrice = price-discount;
        System.out.println("Iphone 17 pro max Smartphone : ");
        System.out.println("Original Price: "+price);
        System.out.println("Discount: "+discount);
        System.out.println("Final Price: "+finalPrice); 
    } 

}
public class Mobile {
    public static void main(String[] args) {
        Smartphone s1 = new Samsung(70000);
        s1.calculateDiscount();
        System.out.println();
        Smartphone s2 = new Iphone(160000);
        s2.calculateDiscount();
        System.out.println();
    }
}
