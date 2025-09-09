package threads;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CompletableFutureExample {
    public static void main(String[] args) {

        //we have to pass

        CompletableFuture completableFuture=CompletableFuture.runAsync(
                ()->System.out.println("hellow")
        );


        CompletableFuture completableFuture1=CompletableFuture.supplyAsync(
                ()->{
                    return "hi buvanesh";
                }
        );

        CompletableFuture completableFuture2=CompletableFuture.supplyAsync(
                ()->{
                    return "hi buvanesh";
                }
        );

        //Future

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<Integer> future = executor.submit(() -> {
            Thread.sleep(1000);  // simulate delay
            return 10;
        });
    }
}
