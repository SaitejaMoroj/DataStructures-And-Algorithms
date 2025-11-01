package Arrays;
import java .util.Scanner;
public class BasicArray {

    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
        System.out.print("Enter the value of the n:?");
        int n=sc.nextInt();
        int [ ] arr ={10,20,45,78,96};

        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        //inistalization
        int [] x1=new int[4];//array of the index 0- is being created
    }
}
