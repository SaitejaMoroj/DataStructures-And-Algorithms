package Arrays;
import java.util.Scanner;
public class MinimumElement {
    public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the array:");
        int n=sc.nextInt();
        int min=Integer.MAX_VALUE;
        int []x=new int[n];
        for(int i=0;i<n;i++){
            x[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            if(x[i]<min){
                min=x[i];
            }
        }
        System.out.println(min);
    }
}
