package Arrays;
import java.util.Scanner;
public class PrintingNegativeValues {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("ENter the value of n:");
        int n=sc.nextInt();
        int [] x=new int[n];
        for(int i=0;i<n;i++){
            x[i]=sc.nextInt();
        }
        //printing the -ve values
        for(int i=0;i<n;i++){
            if(x[i]<0) {
                System.out.println(x[i]);
            }
        }



    }
}
