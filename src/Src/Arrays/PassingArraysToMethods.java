package Arrays;
import  java.util.Scanner;
public class PassingArraysToMethods{
    public static void main(String[] args) {
       int []x={10,3,4,5,7,9};
       change(x);
        System.out.println(x[2]);
    }
    public static void change(int[] x){
         x[2]=100;
    }
}

