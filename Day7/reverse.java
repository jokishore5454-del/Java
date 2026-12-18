import java.util.Scanner;
public class reverse{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str ,rev="";
        str = sc.nextLine();
        int n=str.length();
        for(int i = n-1;i>=0;i--){
            rev+=str.charAt(i);

        }
        System.out.println(rev);
        System.out.println(str.equalsIgnoreCase(rev)?"palindrome":"not palindrome");
    }
}