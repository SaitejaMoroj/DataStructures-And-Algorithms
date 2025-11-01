package CollectionFrameworks.ListInterfaces.ArrayList.Queue;
import java.util.*;
public class Priority {
    //In the priority queue we have the priority based processing
    static void Priority() {
        //PriorityQueue<Integer> pq = new PriorityQueue<>();//min priority queue
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());//it takes the max priority queue base it reverse the order

        pq.add(10);
        pq.add(5);
        pq.add(7);
        System.out.println(pq.peek());//the smallest element has the highest priority
        System.out.println(pq);//Guarantee -topmost will be processed first
        System.out.println(pq.poll());//used to remove the element of top priority
        System.out.println(pq.peek());




    }

    public static void main(String[] args) {
        Priority();
    }

}
