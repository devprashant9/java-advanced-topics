package multithreading.basics;

public class ThreadClass extends Thread{

    @Override
    public void run() {
        for (double i = 0; i <= 1000000000.0; i++) {
            if(i % 1000000000.0 == 0) {
                System.out.println(i + " Extends");
                System.out.println(Thread.currentThread().getName());
            }
        }
    }
}
