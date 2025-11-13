package multithreading.lifecycle;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread();
        System.out.println(t1.getState()); // NEW

        t1.start();
        System.out.println(t1.getState()); // RUNNABLE / RUNNING

        Thread.sleep(100);
        System.out.println(t1.getState()); // TIMED_WAITING

        t1.join();
        System.out.println(t1.getState()); // TERMINATED
    }
}

// Thread LifeCycle

// New State: Created
// Runnable: Ready to Run
// Running: Running
// Blocked/Waiting: Waiting For Resources
// Terminated: Finished Executing
