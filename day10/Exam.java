class Examiner{
    private String Name;
    private String Rollno;
    private int Totalmark = 100;
    private double Mark;
    private boolean Result;
    public Examiner(String name, String rollno, double mark) {
        this.Name = name;
        this.Rollno = rollno;
        this.Mark = ((mark<=100?mark:0));
        this.Result = ((this.Mark>=45?true:false));

    }
    public String getName() {
        return Name;
    }
    public String getRollno() {
        return Rollno;
    }
    public double getMark() {
        return Mark;
    }
    public String isResult() {
        return (Result?"pass":"fail");
    }
    void DisplayResult(){
        System.out.println("Name of the Student : "+Name);
        System.out.println("Rollno of the Student : "+Rollno);
        System.out.println("Mark of the Student : "+Mark+"/"+Totalmark);
        System.out.println("Result of the Student : "+(Result?"pass":"fail"));
    }
    


    
}




public class Exam {
    public static void main(String[] args) {
        Examiner s1 = new Examiner("Arish","10",90.0);
        Examiner s2 = new Examiner("Kishore","18",90.0);
        Examiner s3 = new Examiner("Mari","22",70.0);
        Examiner s4 = new Examiner("Raj","80",101.0);
        Examiner s5 = new Examiner("Kumar","12",40.0);
        Examiner[] arr = {s1,s2,s3,s4,s5};
        for(Examiner s: arr){
            s.DisplayResult();
        }

        
    }
}