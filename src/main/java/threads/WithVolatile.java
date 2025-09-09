package threads;

import java.util.concurrent.ExecutorService;

class SharedDataVolatile {
  volatile  boolean running = true; // Not volatile (may be cached)
}

// the worker thread might see its new value.
//This means that the worker thread might stop running.
public class WithVolatile {
    public static void main(String[] args) throws InterruptedException {
        SharedDataVolatile data = new SharedDataVolatile();

        // Thread 1: Keeps running while 'running' is true
        Thread worker = new Thread(() -> {
            long counter = 0;

            while (data.running) {
                counter++;
            }
            System.out.println("Worker thread stopped."+counter+" iterations");
        });
        worker.start();

        // Main thread waits and then stops the worker
        Thread.sleep(1000);
        data.running = false; // Might NOT be visible to worker thread
        System.out.println("Main thread set running=false.");
    }
}