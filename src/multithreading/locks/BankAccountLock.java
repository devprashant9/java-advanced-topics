package multithreading.locks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccountLock {
    private int balance = 100;

    private final Lock lock = new ReentrantLock();

    public void withdraw(int amount) throws InterruptedException {
        try {
            if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                if (balance >= amount) {
                    try {
                        System.out.println(Thread.currentThread().getName() + " Proceeding Withdrawal");
                        Thread.sleep(3000);
                        balance -= amount;
                        System.out.println("Withdrawal Completed: Amount Rem: " + amount);
                    } catch (Exception e) {
                        Thread.currentThread().interrupt();
                        System.out.println(e);
                    } finally {
                        lock.unlock();
                    }
                } else {
                    System.out.println(Thread.currentThread().getName() + " Insufficient Withdrawal");
                }
            } else {
                System.out.println(Thread.currentThread().getName());
                System.out.println("Will Try Again Later");
            }
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }
}
