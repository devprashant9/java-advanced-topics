package generics;

import java.util.ArrayList;

public class GenericsReason {
    public static void main(String[] args) {

        // Before Java 5
        ArrayList list = new ArrayList();
        list.add("Hello");
        list.add(123);
        list.add(20.20);

        Object o = list.get(0); // Because Every Class Extends Object Class. Needs Manual Casting
        String o1 = (String) list.get(1); // Assuming This We Did Unknowingly But Will Cause Exception at Runtime

        // After Java 5
        ArrayList<String> list1 = new ArrayList<>(); // Diamond Operator
        list1.add("Hello");
        // list1.add(123); // Compile Time Error
        // list1.add(20.20); // Compile Time Error
        String s = list1.get(0); // No Manual Casting Needed. No Mistakes As Well

    }
}

// Introduced in Java 5

// Why Generics
// Type Safety
// Manual Casting
// No Compile Time Checking
// Reusability
