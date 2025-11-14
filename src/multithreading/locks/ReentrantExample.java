package multithreading.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantExample {
    private  final Lock lock = new ReentrantLock();

    public void outerMethod() {
        lock.lock(); // 1st Lock
        try {
            System.out.println("Outer Method");
            innerMethod();
        } finally {
            lock.unlock();
        }
    }

    public void innerMethod() {
        lock.lock(); // 2nd Lock
        try {
            System.out.println("Inner Method");
        } finally {
            lock.unlock();
        }
    }
}

// Example of Deadlock
// 2 Threads Depends Upon Each Other To Finish Their Own Execution So That Other Continues

// Reentrant Lock
// Locks Can Be Applied Multiple Times By Keeping a Count By a Single Method
// When Unlocks Count is Reduced