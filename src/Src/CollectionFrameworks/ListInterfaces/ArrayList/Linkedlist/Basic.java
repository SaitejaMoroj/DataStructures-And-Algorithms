package CollectionFrameworks.ListInterfaces.ArrayList.Linkedlist;
import java.util.*;

public class Basic {
    static void Linkedlist(){
        LinkedList<Integer> arr=new LinkedList<>();
        arr.add(1);
        arr.add(2);
        System.out.println(arr.get(1));  //it used to get the element at index1
        arr.set(1,10);//used to modify the index
        System.out.println(arr.contains(100));
    }

    public static void main(String[] args) {
        Linkedlist();
    }
}
