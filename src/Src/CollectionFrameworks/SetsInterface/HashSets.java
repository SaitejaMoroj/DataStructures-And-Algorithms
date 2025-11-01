package CollectionFrameworks.SetsInterface;
import java.util.*;
public class HashSets {
    static void def(){
        HashSet<Integer> set = new HashSet<>();
        //Hashset is the unique collection of the unordered elements and there are unique
        //it uses the hasing internally
    set.add(1);
    set.add(2);
    set.add(3);
    set.add(14);
    set.add(5);
        System.out.println(set);//output 1,2,3 and there is no prior order for it
        set.add(1);
        set.add(1);
        set.add(2);
        System.out.println(set);//it contains only the unique not the duplicates
        set.remove(1);
        System.out.println(set.contains(1));//false because we removed it



    }


    public static void main(String[] args) {
        def();
    }
}
