package Arrays;

import java.util.ArrayList;
import java.util.Collections;
public class ArrayLists {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(25);//adding from back
        arr.add(21);
        arr.add(18);
        arr.add(20);
        System.out.println(arr.get(0 ));
        arr.set(3,50);//we set the value at the particular index
        System.out.println(arr.get(3));
        int n=arr.size();//here no array length we use the size
        Collections.reverse(arr);//in the collections we have these
        int i=0;
        int j=i+1;
        while(i<j){
            int temp=arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);//swap condition
        }

    }
}
