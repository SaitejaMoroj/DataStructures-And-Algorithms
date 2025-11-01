package Arrays;
import java.util.Scanner;
public class ProductOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[] x1=new int[n];
        int product=1;
        for(int i=0;i<n;i++){
            x1[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            product*=x1[i];
        }
        System.out.print("The product of the array"+product);
    }
}
