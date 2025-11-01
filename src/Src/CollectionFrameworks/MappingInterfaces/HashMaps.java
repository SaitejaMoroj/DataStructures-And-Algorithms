package CollectionFrameworks.MappingInterfaces;
import java.util.*;
import java.util.HashMap;

public class HashMaps {
    //in the mapping interface key->value means key is mapped with the value
    //Ex:-Rolllno-1 studentname:-Aman
    //Ex-2        -2             karun keys are unique always
    static void Sorted() {
        HashMap<Integer, String> mp = new HashMap<>();//unordered
        mp.put(2, "Aman");//put is used to add the values
        mp.put(1, "Rohan");
        mp.put(3, "Priya");
        mp.put(4, "Aman");
        System.out.println(mp);
        for(var key : mp.keySet()) {
            System.out.println(key);
        }
        mp.put(1, "Roshan");//previous 1st value will be over writes by the new value
        mp.putIfAbsent(5,"sai");//it gives the value when ever the value is not present
        System.out.println(mp);
        System.out.println(mp.get(2));//used to retrive the data
        System.out.println(mp.containsKey(5));//return the boolean
        System.out.println(mp.containsValue("Rohan"));
        System.out.println(mp.entrySet());//gives the whole key and the value
        System.out.println(mp.keySet());
        System.out.println(mp.values());


    }

    public static void main(String[] args) {
        Sorted();
    }

}
