package threads;

public class Deadlock {
    public static void main(String[] args) {
        final String resource1 = "foo";
        final String resource2 = "bar";
//        A deadlock in Java (or any multithreaded environment) is a situation where
//        two or more threads are blocked forever, each waiting for the other to release a resource.
        // t1 tries to lock resource1 then resource2
        Thread t1 = new Thread() {
            public void run() {
                synchronized (resource1) {
                    System.out.println("Thread 1: locked resource 1");   // first print statement
                    try { Thread.sleep(100);} catch (Exception e) {
                        e.printStackTrace();
                    }
                    synchronized (resource2) {
                        System.out.println("Thread 1: locked resource 2");   // second print statement
                    }
                }
            }
        };
        // t2 tries to lock resource2 then resource1
        Thread t2 = new Thread() {
            public void run() {
                synchronized (resource2) {
                    System.out.println("Thread 2: locked resource 2");    // third print statement
                    try { Thread.sleep(100);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    synchronized (resource1) {
                        System.out.println("Thread 2: locked resource 1");    // fourth print statement
                    }
                }
            }
        };
        t1.start();
        t2.start();
    }
}