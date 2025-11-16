package collections.ListInterface;

import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListImplementation {
    public static void main(String[] args) {

        CopyOnWriteArrayList<Integer> list = new CopyOnWriteArrayList<>();

    }
}

// Creates a Copy And Updates The Write Operation
// Threads Reading ArrayList Are Not Affected

// Reference is Changed To Modified List
// So That Future Reads Are From Updated Values

// Usage: Read Intensive
// Disadvantages: Memory Overhead