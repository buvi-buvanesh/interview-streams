package threads;

class BankAccountSynch {
    private int balance = 1000;

    // Synchronized method

    //ensures that only one thread can access a shared resource at a time,
    public synchronized void withdraw(int amount) {
        if (balance >= amount) {
            System.out.println(Thread.currentThread().getName() + " is withdrawing ₹" + amount);
            balance -= amount;
            System.out.println("Remaining balance: ₹" + balance);
        } else {
            System.out.println("Insufficient balance for " + Thread.currentThread().getName());
        }
    }
}

public class SynchronizedMethodDemo {
    public static void main(String[] args) {
        BankAccountSynch account = new BankAccountSynch();

        // Thread 1 tries to withdraw ₹600
        new Thread(() -> account.withdraw(600), "Thread-1").start();

        // Thread 2 tries to withdraw ₹700
        new Thread(() -> account.withdraw(700), "Thread-2").start();
    }
}