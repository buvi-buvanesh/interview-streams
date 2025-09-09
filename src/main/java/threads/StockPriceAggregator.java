//package threads;
//
//import java.util.concurrent.*;
//
//public class StockPriceAggregator {
//
//    public static void main(String[] args) throws Exception {
//        ExecutorService executor = Executors.newFixedThreadPool(3);
//
//        // Default value if any API fails
//        double defaultValue = 100.0;
//
//        CompletableFutureExample<Double> api1 = CompletableFutureExample
//                .supplyAsync(() -> fetchFromApi1(), executor)
//                .exceptionally(ex -> {
//                    System.out.println("API 1 failed: " + ex.getMessage());
//                    return defaultValue;
//                });
//
//        CompletableFutureExample<Double> api2 = CompletableFutureExample
//                .supplyAsync(() -> fetchFromApi2(), executor)
//                .exceptionally(ex -> {
//                    System.out.println("API 2 failed: " + ex.getMessage());
//                    return defaultValue;
//                });
//
//        CompletableFutureExample<Double> api3 = CompletableFutureExample
//                .supplyAsync(() -> fetchFromApi3(), executor)
//                .exceptionally(ex -> {
//                    System.out.println("API 3 failed: " + ex.getMessage());
//                    return defaultValue;
//                });
//
//        // Wait for all to complete and compute average
//        CompletableFutureExample<Void> allOf = CompletableFutureExample.allOf(api1, api2, api3);
//
//        CompletableFutureExample<Double> averageFuture = allOf.thenApply(v -> {
//            try {
//                double sum = api1.get() + api2.get() + api3.get();
//                return sum / 3.0;
//            } catch (Exception e) {
//                throw new RuntimeException("Error computing average", e);
//            }
//        });
//
//        // Get final result
//        Double average = averageFuture.get();
//        System.out.println("Average stock price: " + average);
//
//        executor.shutdown();
//    }
//
//    // Simulated API calls
//    private static double fetchFromApi1() {
//        return 110.5;
//    }
//
//    private static double fetchFromApi2() {
//        throw new RuntimeException("API 2 is down");
//    }
//
//    private static double fetchFromApi3() {
//        return 120.8;
//    }
//}
