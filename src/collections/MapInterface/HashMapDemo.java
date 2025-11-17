package collections.MapInterface;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> hashMap = new HashMap<>();

        hashMap.put(0, "Akshit");
        hashMap.put(1, "Neha");
        hashMap.put(2, "Shubham");

        System.out.println(hashMap);
        System.out.println(hashMap.get(2));

        System.out.println(hashMap.containsKey(5));
        System.out.println(hashMap.containsValue("Shubham"));

        Set<Integer> keys = hashMap.keySet();
        for(Integer i : keys) {
            System.out.println(hashMap.get(i));
        }

        for(Map.Entry<Integer, String> i : hashMap.entrySet()) {
            System.out.println("Key: " + i.getKey() + ", Value: " + i.getValue());
        }
    }
}
