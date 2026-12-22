class Employee{
    private String id;
    private String name;
    private int present;
    private int absent;
    private int Workingdays=30;
     static int MP=0;
     static  int MA=0;
     static String PE="";
     static String AE="";

    public Employee(String id, String name, int present) {
        this.id = id;
        this.name = name;
        this.present = present;
        this.absent=Workingdays-present;
        if(present>MP){
            MP=present;
            PE=name;
        }
        if(absent>MA){
            MA=absent;
            AE=name;
        }
    }
    void show(){
        System.out.println("Employee id :" + id);
        System.out.println("Employee Name :" + name);
        System.out.println("Employee Working days:" + Workingdays);
        System.out.println("Employee present :" + present);
        System.out.println("Employee Absent :" + absent);
        System.out.println("");
    }
    static void mp(){
         System.out.println("Max present : "+PE);
         System.out.println("Max present : "+MP);
         System.out.println("Max Absent : " +AE);
         System.out.println("Max Absent : "+MA);

    }

}
public class Employeedetails{
    public static void main(String[] args){
        Employee e1=new Employee("101", "Arish", 20);
        Employee e2=new Employee("102", "Kishore", 25);
        Employee e3=new Employee("105", "Mari", 16);
        e1.show();
        e2.show();
        e3.show();
        e3.mp();
    

        
    }
} 