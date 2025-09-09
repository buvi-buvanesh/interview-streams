package threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ProducerConsumerFucntion {
    public static void main(String[] args) {
        //Function
        Function<String,Integer>function=(str)->str.length();
        System.out.println(function.apply("buvanesh"));

        //Cosnumer
        Consumer<String>consumer=(str)->System.out.println(str);
        consumer.accept("hellleo");

        //supplier
        Supplier supplier=()->Math.random();
        System.out.println(supplier.get());

        //predicate
        Predicate<Integer> predicate=n->n%2==0;
        System.out.println(predicate.test(5));

        ExecutorService executorService = Executors.newFixedThreadPool(3);
        Future<Integer> fut1 = executorService.submit(() -> result1());
        Future<Integer> fut2 = executorService.submit(() -> result2());
        Future<Integer> fut3 = executorService.submit(() -> result3());

    }

    public static int result1(){
        return 0;
    }
    public static int result2(){
        return 1;
    }
    public static int result3(){
        return 3;
    }
}
