package Arrays;
import java.util.Scanner;
public class SearchElementInArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int [] array=new int[n];
        for(int i=0;i<n;i++) {
            array[i]=sc.nextInt();

        }
        int target=sc.nextInt();
        search( array,target,n);

    }
    public static void search(int []x,int target,int n){
        for(int i=0;i<n;i++){
            if(x[i]==target){
                System.out.print("target is found at index "+i);
            }
            else{
                System.out.print("target is not found at index ");
            }
        }

    }
}
