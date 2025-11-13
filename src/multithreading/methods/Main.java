package multithreading.methods;

public class Main extends Thread{

    public Main(String name) {
        super(name); // Naming a Thread
    }

    @Override
    public void run() {
        for (int i = 0; i <= 5; i++) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(i);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Main main = new Main("Prashant");
        main.start();
        main.interrupt();
        main.join();
        main.setPriority(10);
    }
}

// run()
// start()
// join()
// sleep()
// Constructor(String name) Sets Thread Name
// interrupt

// setPriority() Min = 1, Norm = 5, Max = 10. Only Hint Doesn't Guarantee
// yield() Hint For Scheduler To Give Chance to Next Thread

// t1.setDaemon(true/false) Background Thread, But JVM Don't Wait For Them