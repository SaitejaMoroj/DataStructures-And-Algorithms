package Arrays;
import java.util.Scanner;
public class SumOfArrays {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        int []x1=new int[n];
        for(int i=0;i<n;i++){
            x1[i]=sc.nextInt();
        }
        for(int j=0;j<n;j++){
            sum=sum+x1[j];
        }
        System.out.print("The sum of the element"+sum);
    }
}
