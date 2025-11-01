package CollectionFrameworks.ListInterfaces.ArrayList.Deque;
import java.util.*;
public class Basic {
    //Deque the element can be removed from the front and as well as from the back
    //Head means front rear means back
    static void DequeExamples() {
        Deque<Integer> dq = new ArrayDeque<>();
        dq.addFirst(10);//10
        dq.addFirst(5);//5 10 because 5 is added to the first
        dq.addLast(13);
        dq.addLast(7);
        System.out.println(dq);
        //for removing we use the poll first and the poll last
        System.out.println(dq.pollFirst());
        System.out.println(dq.pollFirst());


    }

    public static void main(String[] args) {
        DequeExamples();
    }

}
