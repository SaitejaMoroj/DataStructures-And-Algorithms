package SortingAlgo.Bubblesorting;
import java.util.Scanner;
public class BasicSort {
    public static void check(int[] nums){
        for(int i=0;i<nums.length;i++){
            if(nums[i]>nums[i+1]){
                int swap=nums[i];
                nums[i]=nums[i+1];
                nums[i+1]=swap;


            }
            System.out.println(nums[i]);
        }
    }
    public static void main(String[] args) {
        //bubble ort is used to sort the array in the linear format(ascending to decending)
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of the n?:");
        int n=sc.nextInt();
        int [] sort=new int [n];
        for(int i=0;i<n;i++){
            sort[i]=sc.nextInt();

        }
        check(sort);

    }

}

