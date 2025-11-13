package multithreading.lifecycle;

public class MyThread extends Thread{
    @Override
    public void run() {
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Paused For 200ms");
    }
}
