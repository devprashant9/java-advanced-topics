package collections.MapInterface;

import java.util.HashMap;
import java.util.LinkedHashMap;

// Uses a Doubly LL With Head & Tail
public class LinkedHashMapDemo {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("Apple", 13);
        linkedHashMap.put("Orange", 20);
        linkedHashMap.put("Guava", 10);

        System.out.println(linkedHashMap);

        linkedHashMap.getOrDefault("Cherry", 0);
        linkedHashMap.putIfAbsent("Grapes", 12);

        HashMap<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Prashant Kumar Jha", 1);
        LinkedHashMap<String, Integer> linkedHashMap1 = new LinkedHashMap<>(hashMap);
        System.out.println(linkedHashMap1);
    }
}
