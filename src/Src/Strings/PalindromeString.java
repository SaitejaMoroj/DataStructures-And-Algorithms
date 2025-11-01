package Strings;
import java.util.Scanner;
public class PalindromeString {
    public static void main(String[] args) {
        //palindrome means the reverse is also same
        //ex:-mom dad malayalam .....
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        int i=0;int j=str.length()-1;
        while(i<=j){
            if(str.charAt(i)!=str.charAt(j)) System.out.println("Not palindrome");
            i++;
            j--;
        }
        System.out.println("Palindrome");

    }
}
