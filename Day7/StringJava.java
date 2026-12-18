import java.util.Scanner;
public class StringJava{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str ;
        str = sc.nextLine();
        int n=str.length();
        int v=0,c=0;
        for(int i=0;i<n;i++){
            char a=str.charAt(i); 
            if(a=='a' || a=='e' || a=='i'|| a=='o' || a=='u'){
                v+=1;
            }else
                c+=1;

        }
        System.out.println(v);
        System.out.print((c));
        

    }
}