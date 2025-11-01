package CollectionFrameworks.ListInterfaces.ArrayList;
import java.util.*;
public class ArraylistsDef {
    static void ArraylistExamples(){
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(1);
        arr.add(2);
        System.out.println(arr.get(1));  //it used to get the element at index1
        arr.set(1,10);//used to modify the index
        System.out.println(arr.contains(100));
    }

    public static void main(String[] args) {
        ArraylistExamples();

    }
}
