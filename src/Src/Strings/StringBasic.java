package Strings;
import java.util.Scanner;
public class StringBasic {
    public static void main(String[] args) {
        char [] ch={'s','a','i'};//character arrays are called as strings
       /* char [] s={'p','r','i','y','a'};
        for(int x:s){
            System.out.println(s+" ");
        }
        for(int i=0;i<s.length;i++){
            System.out.println(s[i]);
        }*/
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(s);
        String s1=sc.next();//if you have entered with the space the spaces are not allowed

//saiteja code if you want to print an particular element from the string use the charAt()&length
        System.out.println(s.charAt(5));//it prints the character at the index 5
    }

}
