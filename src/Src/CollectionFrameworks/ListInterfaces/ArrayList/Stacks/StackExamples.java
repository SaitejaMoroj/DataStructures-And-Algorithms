package CollectionFrameworks.ListInterfaces.ArrayList.Stacks;
import java.util.*;
public class StackExamples {
     static void Stacks() {
        Stack<Integer> st = new Stack<>();
        st.empty();//returns the boolean values
        st.push(1);
        st.push(13);
         System.out.println(st.peek());//used to display the top element
         System.out.println(st.size());
         System.out.println( st.empty());
        st.pop();
        st.push(2);
        st.pop();
    }

    public static void main(String[] args) {
       Stacks();
    }
}
