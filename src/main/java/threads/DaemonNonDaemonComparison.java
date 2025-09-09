package threads;

public class DaemonNonDaemonComparison {
    public static void main(String[] args) {
        // Daemon thread->jvm stops irrespective of whether daemon thread is running or not
        Thread daemonThread = new Thread(() -> {
            System.out.println("Daemon thread started");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Daemon thread completed"); // May not print
        });
        daemonThread.setDaemon(true);

        // Non-daemon thread ->jvm waits till all non-daemon threads complete their tasks
        //user thread
        Thread userThread = new Thread(() -> {
            System.out.println("User thread started");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("User thread completed");
        });

        daemonThread.start();
        userThread.start();

        System.out.println("Main thread exiting");
    }
}