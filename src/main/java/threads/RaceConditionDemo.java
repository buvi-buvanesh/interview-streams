package threads;

class BankAccount {
    private int balance = 1000;

    // NOT synchronized (unsafe)
    //so it works on with negative balence secenerio
    public void withdraw(int amount) {
        if (balance >= amount) {
            System.out.println(Thread.currentThread().getName() + " is withdrawing ₹" + amount);

            // Simulate delay (exposes race condition)
            try { Thread.sleep(100); } catch (InterruptedException e) {}

            balance -= amount;
            System.out.println("Remaining balance: ₹" + balance);
        } else {
            System.out.println("Insufficient balance for " + Thread.currentThread().getName());
        }
    }
}

public class RaceConditionDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        // Thread 1 tries to withdraw ₹600
        new Thread(() -> account.withdraw(600), "Thread-1").start();

        // Thread 2 tries to withdraw ₹700
        new Thread(() -> account.withdraw(700), "Thread-2").start();
    }
}