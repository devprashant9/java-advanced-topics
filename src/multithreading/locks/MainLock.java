package multithreading.locks;

public class MainLock {
    public static void main(String[] args) {
        BankAccountLock bankAccount = new BankAccountLock();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                try {
                    bankAccount.withdraw(50);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        Thread t1 = new Thread(runnable, "Thread-1");
        Thread t2 = new Thread(runnable, "Thread-2");

        t1.start();
        t2.start();
    }
}

