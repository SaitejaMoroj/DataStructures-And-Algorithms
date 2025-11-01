package SortingAlgo.Bubblesorting;

import java.util.ArrayList;
import java.util.Scanner;

public class MoveAllZerosToTheEnd {
    public static void print(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println( );
    }
    public static void main(String[] args) {
        int []arr={1,2,0,5,6,7,0,11};
        int n=arr.length;
        int j=0;
        for(int i=0;i<n;i++){
            if(arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;

            }
        }
        print(arr);

        }

    public static class SortbasicBubble {
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            ArrayList<Integer> arr=new ArrayList<>();
            int n=sc.nextInt();
            for(int i=0;i<n;i++){
                arr.add(sc.nextInt());//to get the element we use the arr.get()
            }
            for(int j=0;j<arr.size()-1;j++){
                if(arr.get(j)>arr.get(j+1)){
                    System.out.print("Not sorted");

                }

            }
            System.out.print("sorted");
        }
    }
}

