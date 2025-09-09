package threads;

class Signal {
    private boolean isSignaled = false;

    public synchronized void waitForSignal() {
        while (!isSignaled) {
            try {
                System.out.println(Thread.currentThread().getName() + " waiting for signal...");
                wait(); // releases the lock and waits
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println(Thread.currentThread().getName() + " got the signal!");
    }

    public synchronized void sendSignal() {
        isSignaled = true;
        notify(); // wakes up one waiting thread
        System.out.println(Thread.currentThread().getName() + " sent the signal.");
    }
}

public class ThreadSignalingExample {
    public static void main(String[] args) {
        Signal signal = new Signal();

        // Thread 1: Waits for signal
        Thread waitingThread = new Thread(() -> {
            signal.waitForSignal();
        }, "WaitingThread");

        // Thread 2: Sends signal after 2 seconds
        Thread signalingThread = new Thread(() -> {
            try {
                Thread.sleep(2000);
                signal.sendSignal();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "SignalingThread");

        waitingThread.start();
        signalingThread.start();
    }
}
