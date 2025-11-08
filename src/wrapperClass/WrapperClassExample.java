package wrapperClass;

import java.util.ArrayList;
import java.util.List;

public class WrapperClassExample {
    public static void main(String[] args) {

        // Java is not Purely Object-Oriented Language
        // Because It has Primitives Also

        // List<int> list = new ArrayList<>(); // not allowed
        List<Integer> list2 = new ArrayList<>(); // allowed

        // Using Object
        Integer a1 = 10;

        // Using Primitive
        int a2 = 10;

        Integer b1 = null; // can hold null i.e. absense of value
        // int b2 = null; // not allowed

        // usage of new is deprecated
        // same values but still takes memory in heap
        Integer integer1 = new Integer(20);
        Integer integer2 = new Integer(30);
        System.out.println(integer1.equals(integer2)); // false

        // Using valueOf()
        Integer integer3 = Integer.valueOf(50);
        Integer integer4 = Integer.valueOf(50);
        System.out.println(integer3 == integer4); // true

        // Auto Boxing
        Integer val = 5; // Primitive to Object Automatically

        // Un Boxing
        int value = val; // Object to Primitive

        // Same We Have For Other Primitives As Well
        Float f = 0.5f;
        Boolean b = false;
        Double d = null;
        Long l = 1L;
        Character c = 'A';
        Byte b5 = 2;
        Short s1 = 10;


    }
}
