package collections.ListInterface;

import java.util.List;
import java.util.Vector;

// synchronized: Thread Safe, Thus Overhead
// Legacy
public class VectorListImplementation {
    public static void main(String[] args) {
        Vector<Integer> list = new Vector<>();
        System.out.println(list.capacity());

        list.add(10);
        list.add(50);
        list.add(80);
        list.add(30);
        list.add(90);
        System.out.println("List is: " +list);

        System.out.println("Remove Item By Value: " +list.remove(Integer.valueOf(50)));
        System.out.println("List is: " +list);

        System.out.println("Remove Item By Index: " +list.remove(2));
        System.out.println("List is: " +list);

        System.out.println("Size of Linked List: " +list.size());

        list.add(3, 60);
        System.out.println("New List is: " +list);

        list.sort(null);
        System.out.println("Sorted Linked List: " +list);

        System.out.println("If Element Exists: " +list.contains(50));
    }
}
