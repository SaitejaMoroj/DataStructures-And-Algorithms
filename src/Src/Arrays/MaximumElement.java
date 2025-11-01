package Arrays;
import java.util.Scanner;
public class MaximumElement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of elements you want to enter: ");
        int n = input.nextInt();
        int [] x=new int[n];
        //int max=x[0];
        int max=Integer.MIN_VALUE;//means MIN_Value is the lowest value
        for(int i=0;i<n;i++){
            x[i]=input.nextInt();

        }
        for(int i=0;i<n;i++){

            if(x[i]>max) {
                max = x[i];
            }


        }
        System.out.println(max);
    }
}
