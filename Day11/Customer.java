/**
 * InnerTest
 */
interface Vehicle {
    void show();
    
}
class  Hero implements Vehicle {
    private String name;
    private String ID;
    private String reg;
    private int price;

    
    public Hero(String name,String id,String reg,int price){
        this.name=name;
        this.ID=id;
        this.reg=reg;
        this.price=price;
    }
    @Override
    public void show(){
        System.out.println("The vehicle name: "+name);
        System.out.println("The vehicle ID: "+ID);
        System.out.println("The vehicle Registriction: "+reg);
        System.out.println("The vehicle price: $"+price);
    }
}
public class Customer{

    public static void main(String[] args) {
        Vehicle v1=new Hero("Hero Splender","2025-2026","76",1346);
        v1.show();


    }
}