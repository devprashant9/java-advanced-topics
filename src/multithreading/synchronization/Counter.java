package multithreading.synchronization;

public class Counter {
    private int count;

    public int getCount() {
        return count;
    }

    public synchronized void increment() {
        this.count++;
    } // Also Known As Critical Section
}
