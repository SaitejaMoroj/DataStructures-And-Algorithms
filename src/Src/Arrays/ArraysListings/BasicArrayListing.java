package Arrays.ArraysListings;
import java.util.ArrayList;
import java.util.Collections;
public class BasicArrayListing {
    public static void main(String[] args) {
        //array list does not have the fixed size
        ArrayList<Integer>l1=new ArrayList<>();
        ArrayList<Boolean>l2=new ArrayList<>();
        l1.add(1);//it adds the element
        l1.add(5);

        //how to acess the element
        //System.out.println(l1[0]);it works in the array not in the array list
        l1.add(1,100);//these means at the index of 1 element 100 is being stored

        System.out.println(l1.get(1));
        for(int i=0;i<l1.size();i++){
            System.out.println(l1.get(i));
        }
        System.out.println(l1);
//changing the element value at the particular index
        l1.set(1,200);//it is used to set the element value at the particular index
        System.out.println(l1);
        l1.remove(2);
        System.out.println(l1);
        l1.remove(Integer.valueOf(1));//it remove the complete value of the 1
        System.out.println(l1);
        System.out.println(l1.contains(200));
        Collections.sort(l1);
    }
}
