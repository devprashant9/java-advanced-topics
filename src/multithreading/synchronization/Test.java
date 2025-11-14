package multithreading.synchronization;

public class Test {
    public static void main(String[] args) {
        Counter counter = new Counter();

        MyThread myThread1 = new MyThread(counter);
        MyThread myThread2 = new MyThread(counter);

        myThread1.start();
        myThread2.start();

        try {
            myThread1.join();
            myThread2.join();
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println(counter.getCount());
    }
}

// Synchronization
// Method Can Be Synchronized
// A Block Can Also Be Synchronized Using synchronized Keyword
// Multiple Thread Accessing Same Resources Known As Race Condition
// Critical Section: After Giving "synchronized" Keyword
// Mutual Exclusion: When We Avoid Threads Accessing Resources From Critical Section

// Locks: Preventing Threads From Accessing Resources
// Intrinsic Lock: Built-in on All Java Object. Comes Into Play When "synchronized" Keyword is Used.
// Explicit Lock: Advanced and Manual Using "Lock" Class. More Flexibility And Control