import java.util.Scanner;
public class Train {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number of train :");
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b=new int[n];
        int k = 0;
        for(int i =0;i<n;i++){
            System.out.print("Enter a Arrival time of "+i+"train: ");
            a[i] = sc.nextInt();    
        }
        for(int i=0;i<n;i++){
            System.out.print("Enter a Departure time of "+i+"train: ");
            b[i] = sc.nextInt(); 

        }
        for(int i=0;i<n;i++){
            int m=i+1;
             m=(m>=n)?4:m;
            if(m<=n){

                 if(b[i]>=a[m] || b[i] > b[m] ){
                k+=1;

            }
           
           

        }

        }
        System.out.println("Minimum Platform Require: "+k);
    }
    
}
