package threads;

class SharedData {
    boolean running = true; // Not volatile (may be cached)
}

//the data.runnning variable is not declared as volatile, so there’s a chance
// that the worker thread might see its old value instead of the updated value.
//This means that the worker thread might continue running even though the main thread has requested it to stop.
public class WithoutVolatile {
    public static void main(String[] args) throws InterruptedException {
        SharedData data = new SharedData();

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