package CollectionFrameworks.ListInterfaces.ArrayList.Queue;
import java.util.*;
public class QueueCollections {
    public static void Queue() {
        LinkedList<Integer> q = new LinkedList<>();//queue depends up on the linkedlist

     q.offer(1);//offer means addition
        q.offer(2);
        q.offer(3);
        q.offer(4);
        System.out.println( q.peek() );//used to retrive the top element
        System.out.println( q.poll() );//used to remove the first element
        System.out.println(q.peek());
        System.out.println(q.isEmpty());
        System.out.println(q.size());
        System.out.println(q);
    }

    public static void main(String[] args) {
        Queue();
    }
}
