package Arrays;
import java.util.Scanner;
public class MultOddAndAddEvenIndex {
    public static void main(String[] args) {
        int [] x1={10,3,4,5,7,9};
        change(x1);

    }
    public static void change(int[] arr){
        for(int i=0;i<arr.length;i++){
            if(i%2==0){
                arr[i]=arr[i]*2;
            }
            else{
                arr[i]=arr[i]+10;
            }
        }
        for(int j=0;j<arr.length;j++) {


            System.out.print(" "+arr[j]);
        }
    }
}
