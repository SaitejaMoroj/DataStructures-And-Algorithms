package Arrays;
import java.util.ArrayList;
import java.util.Scanner;


public class SecondmaxElement {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x = new int[n];
        int firstmax = Integer.MIN_VALUE;
        int secondmax = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();

        }
        for(int i=0;i<n;i++){
            if(x[i]>firstmax){
                firstmax=x[i];
            }
        }
        for(int i=0;i<n;i++){
            if(x[i]>secondmax && x[i]!=firstmax){
                secondmax=x[i];
            }
        }
        System.out.println(firstmax);
        System.out.println(secondmax);
    }
}
