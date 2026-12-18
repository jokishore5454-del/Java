import java.util.Scanner;
public class repeat{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str ;
        int rep=0;
        str = sc.nextLine();
        int n=str.length();
        for(int i =0;i<n;i++){
            char a = str.charAt(i);
            for(int j=i+1;j<n;j++){
                char b = str.charAt(j);
            if(a==b){
                 rep+=1;
                System.out.println(a);
               
            }

            }

        }
        System.out.println(rep);
    }
}