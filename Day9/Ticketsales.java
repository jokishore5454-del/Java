import java.lang.reflect.Array;

class Tickets{
    private String Name;
    private String EventName="Gladiator Show";
    private String TicketType;
    static int count=0,vipcount=0,normal=0;
    private int VipPrice=1200,Normal=600;

    public Tickets(String name, String ticketType) {
        this.Name = name;
       
        this.TicketType = ticketType;
        count++;
        if(TicketType.equals("Vip"))vipcount++;
        else normal++;

    }
    public Tickets(){
        this.Name="";
        this.TicketType="";

    }
    void DisplayTickets(){
        System.out.println("C.Name : "+Name);
        System.out.println("EventName : "+EventName);
        System.out.println("TicketType : "+TicketType);
        System.out.println("TicketPrice : "+(TicketType.equals("Vip")?VipPrice:Normal));
    }
    static void total(){
        System.out.println("Total Count : "+count);
        System.out.println("Total Vip count : "+vipcount);
        System.out.println("Normal Count : "+normal);
    }


    

}


public class Ticketsales {
    public static void main(String[] args) {
        Tickets t1 = new Tickets("Arish","Vip");
        Tickets t2 = new Tickets("Kishore","Vip");
        Tickets t3 = new Tickets("MariDurai","Vip");
        Tickets t4 = new Tickets("Mari","Normal");
        Tickets t5 = new Tickets("Guhan","Normal");
        Tickets t6 = new Tickets("Senthil","Vip");
        Tickets t7 = new Tickets("Thiruna","Normal");
        Tickets t8 = new Tickets("Sriram","Normal");
        Tickets t9 = new Tickets("Mathavan","Vip");
        Tickets t10 = new Tickets("Kalidhas","Normal");
        Tickets t11 = new Tickets("Ashok","Vip");
        Tickets total[] = {t1,t2,t3,t4,t5,t6,t7,t8,t9,t10,t11};
        for(Tickets t:total){
            t.DisplayTickets();


        }
        Tickets.total();
        



        
    }
    
}