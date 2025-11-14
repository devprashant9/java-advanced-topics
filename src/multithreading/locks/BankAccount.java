package multithreading.locks;

public class BankAccount {
    private int balance = 100;

    public synchronized void withdraw(int amount) throws InterruptedException {
        System.out.println(Thread.currentThread().getName() +" Attempting Withdrawal");
        if(balance >= amount) {
            System.out.println(Thread.currentThread().getName() +" Proceeding Withdrawal");
            Thread.sleep(10000);
            balance -= amount;
            System.out.println("Withdrawal Completed: Amount Rem: " +amount);
        } else {
            System.out.println(Thread.currentThread().getName() +" Insufficient Withdrawal");
        }
    }
}
