package Arrays;
import java.util.Scanner;
import java.util.Arrays;
public class Sortings {
    public static void main(String[] args) {
        //sort->Elements in to ascending order
        int [] arr={4,1,7,5,-3,10,2};
        print(arr);
        Arrays.sort(arr);//sort is the builtin

    }
    public static void print(int [] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}

