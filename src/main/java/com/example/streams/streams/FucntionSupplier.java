package com.example.streams.streams;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FucntionSupplier {

    public static void main(String[] args) {
        Function<String,Integer> fun=str->str.length();
        int result=fun.apply("buvanesh");
        System.out.println(result);


        Supplier<Double> supplier=()->Math.random();
        System.out.println(supplier.get());


        Consumer<String> stringConsumer=s -> {
            System.out.println(s);
        };
        stringConsumer.accept("buvanehs");

        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println(isEven.test(4));  // Output: true
    }
}
