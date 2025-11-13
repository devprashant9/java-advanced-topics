package multithreading.basics;

public class RunnableInterface implements Runnable{
    @Override
    public void run() {
        for (int i = 0; i <= 100000; i++) {
            if(i % 100000 == 0) {
                System.out.println(i + " Implements");
                System.out.println(Thread.currentThread().getName());
            }
        }
    }
}
