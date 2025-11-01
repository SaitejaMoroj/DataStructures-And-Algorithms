package Arrays;
import java.util.Scanner;
public class InputForArrays {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int [] x=new int[n];
        for(int i=0;i<n;i++){
           x[i]=sc.nextInt();

        }
        for(int i=0;i<n;i++) {


            System.out.println(x[i]);
        }
    }
}
