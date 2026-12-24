import java.util.Scanner;
public class magical{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int k=0;
        do{

            if(num%2==0){
                 num = num/2;
                 System.out.print(num+" ");
                k+=1;
            }
            else{
                num = num*3+1;
                System.out.print(num+" ");
                k+=1;
            }
               
        }while(num!=1);
        System.out.println(k);

    }
}