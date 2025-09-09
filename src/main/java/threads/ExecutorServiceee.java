package threads;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane;
import java.util.concurrent.*;

public class ExecutorServiceee {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorServiceee= Executors.newFixedThreadPool(1);

        Runnable runnable=()-> System.out.println("runnable");
        Callable callable=()-> "calllable";

        executorServiceee.submit(runnable);
        Future future=executorServiceee.submit(callable);
        System.out.println(future.get());
        executorServiceee.shutdown();
    }
}
