package CollectionFrameworks.SetsInterface;
import java.util.*;
public class LinkedHashsetsss {
    static void teting(){
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        //It used to print the elements based up on our order of the entry
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(14);
        set.add(5);
        System.out.println(set);//output 1,2,3 and there is no prior order for it
        set.add(1);
        set.add(1);
        set.add(2);
        System.out.println(set);//it preserves the order of insertion and use the linkedlist  no duplicates and unordered
        set.remove(1);
        System.out.println(set.contains(1));//false because we removed it

    }
    public static void main(String[] args) {
        teting();

    }
}
