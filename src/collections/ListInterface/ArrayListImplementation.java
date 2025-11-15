package collections.ListInterface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListImplementation {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(50);

        System.out.println(list.size());
        System.out.println(list.get(2));

        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        for(Integer num : list) {
            System.out.println(num);
        }

        System.out.println(list.contains(20));

        list.remove(2);
        list.add(1, 56);

        list.set(0, 100);

        System.out.println(list);

        List<Integer> list1 = new ArrayList<>(16);

        List<Integer> list2 = Arrays.asList(10, 52, 60, 80);
        List<Integer> integers = List.of(20, 30, 80);
    }
}

// Internal Optimization
// By Default Capacity is 10
// However, Capacity is 0 For An Empty ArrayList
// 10 is Allotted After Inserting First Element
// It Also Has Growth Factor, By Default Its 1.5x