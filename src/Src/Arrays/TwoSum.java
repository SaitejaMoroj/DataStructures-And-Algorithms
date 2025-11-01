package Arrays;
import java.util.Arrays;
import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int target= sc.nextInt();
        Twosums(arr,target,n);


    }
    public static void Twosums(int []x1,int target,int n){
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(x1[i]+x1[j]==target){
                    System.out.println(x1[i]+" "+x1[j]);
                }

            }

        }

    }
}
