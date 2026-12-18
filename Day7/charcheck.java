import java.util.Scanner;
public class charcheck{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str ;
        str = sc.nextLine();
        int n=str.length();
         System.out.println("Enter a character : ");
        char v = sc.next().charAt(0);
        for(int i=0;i<n;i++){
            char a=str.charAt(i);
           if(a==v){
            System.out.println("yes"+(i+1));
           }
           else{
            System.out.println("No");
           }
            
        }

          
        

    }
}