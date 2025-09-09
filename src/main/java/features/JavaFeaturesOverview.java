//package features;// ComprehensiveJavaFeaturesWithExamples.java
//
//public class JavaFeaturesOverview {
//
//    public static void main(String[] args) {
//        java8Features();
//        java9Features();
//        java10Features();
//        java11Features();
//        java12Features();
//        java13Features();
//        java14Features();
//        java15Features();
//        java16Features();
//        java17Features();
//        java18Features();
//        java19Features();
//        java20Features();
//        java21Features();
//    }
//
//    public static void java8Features() {
//        System.out.println("Java 8 Features:");
//        // Lambda Expressions
//        Runnable r = () -> System.out.println("Hello from Lambda!");
//        r.run();
//
//        // Streams API
//        java.util.List<String> list = java.util.Arrays.asList("a", "b", "c");
//        list.stream().forEach(System.out::println);
//
//        // Default Methods
//        interface DefaultMethodExample {
//            default void defaultMethod() {
//                System.out.println("Default Method");
//            }
//        }
//
//        // Optional Class
//        java.util.Optional<String> optional = java.util.Optional.of("Hello");
//        optional.ifPresent(System.out::println);
//
//        // New Date and Time API
//        java.time.LocalDate date = java.time.LocalDate.now();
//        System.out.println(date);
//    }
//
//    public static void java9Features() {
//        System.out.println("Java 9 Features:");
//        // Module System
//        System.out.println("Module System introduced.");
//
//        // JShell
//        System.out.println("JShell: Interactive Java Shell.");
//
//        // Collection Factory Methods
//        java.util.List<String> list = java.util.List.of("a", "b", "c");
//        System.out.println(list);
//
//        // Private Interface Methods
//        interface PrivateMethodExample {
//            private void privateMethod() {
//                System.out.println("Private Method");
//            }
//        }
//    }
//
//    public static void java10Features() {
//        System.out.println("Java 10 Features:");
//        // Local-Variable Type Inference
//        var list = java.util.List.of("a", "b", "c");
//        list.forEach(System.out::println);
//
//        // Unmodifiable Collections
//        var copyOfList = java.util.List.copyOf(list);
//        System.out.println(copyOfList);
//    }
//
//    public static void java11Features() {
//        System.out.println("Java 11 Features:");
//        // New String Methods
//        System.out.println(" ".isBlank());
//
//        // Local-Variable Syntax for Lambda Parameters
//        java.util.function.Consumer<String> print = (var s) -> System.out.println(s);
//        print.accept("Hello");
//
//        // HTTP Client
//        java.net.http.HttpClient client = java.net.http.HttpClient.newHttpClient();
//        System.out.println(client);
//
//        // File Methods
//        java.nio.file.Path path = java.nio.file.Path.of("example.txt");
//        // Uncomment the following line if you have a file named "example.txt"
//        // System.out.println(java.nio.file.Files.readString(path));
//    }
//
//    public static void java12Features() {
//        System.out.println("Java 12 Features:");
//        // Switch Expressions (Preview)
//        int day = 5;
//        String dayName = switch (day) {
//            case 1 -> "Monday";
//            case 2 -> "Tuesday";
//            case 3 -> "Wednesday";
//            case 4 -> "Thursday";
//            case 5 -> "Friday";
//            default -> "Weekend";
//        };
//        System.out.println(dayName);
//
//        // Compact Number Formatting
//        java.text.NumberFormat fmt = java.text.NumberFormat.getCompactNumberInstance();
//        System.out.println(fmt.format(1000));
//    }
//
//    public static void java13Features() {
//        System.out.println("Java 13 Features:");
//        // Text Blocks (Preview)
//        String textBlock = """
//                Hello,
//                World!
//                """;
//        System.out.println(textBlock);
//
//        // Reimplementation of the Legacy Socket API
//        System.out.println("Legacy Socket API reimplemented.");
//    }
//
//    public static void java14Features() {
//        System.out.println("Java 14 Features:");
//        // Switch Expressions
//        int month = 2;
//        int days = switch (month) {
//            case 1, 3, 5, 7, 8, 10, 12 -> 31;
//            case 4, 6, 9, 11 -> 30;
//            case 2 -> 28;
//            default -> throw new IllegalArgumentException("Invalid month");
//        };
//        System.out.println(days);
//
//        // Helpful NullPointerExceptions
//        System.out.println("Helpful NullPointerExceptions introduced.");
//    }
//
//    public static void java15Features() {
//        System.out.println("Java 15 Features:");
//        // Text Blocks
//        String html = """
//                <html>
//                    <body>
//                        <p>Hello, World</p>
//                    </body>
//                </html>
//                """;
//        System.out.println(html);
//
//        // Sealed Classes (Preview)
//        System.out.println("Sealed Classes introduced.");
//    }
//
//    public static void java16Features() {
//        System.out.println("Java 16 Features:");
//        // Records
//        record Point(int x, int y) {}
//        Point p = new Point(1, 2);
//        System.out.println(p);
//
//        // Pattern Matching for instanceof
//        Object obj = "Hello";
//        if (obj instanceof String s) {
//            System.out.println(s.toUpperCase());
//        }
//    }
//
//    public static void java17Features() {
//        System.out.println("Java 17 Features:");
//        // Sealed Classes
//        sealed interface Shape permits Circle, Square {}
//        final class Circle implements Shape {}
//        final class Square implements Shape {}
//
//        // Pattern Matching for switch (Preview)
//        System.out.println("Pattern Matching for switch introduced.");
//    }
//
//    public static void java18Features() {
//        System.out.println("Java 18 Features:");
//        // Simple Web Server
//        System.out.println("Simple Web Server introduced.");
//
//        // UTF-8 by Default
//        System.out.println("UTF-8 is the default charset.");
//    }
//
//    public static void java19Features() {
//        System.out.println("Java 19 Features:");
//        // Virtual Threads (Preview)
//        System.out.println("Virtual Threads introduced.");
//
//        // Structured Concurrency (Preview)
//        System.out.println("Structured Concurrency introduced.");
//    }
//
//    public static void java20Features() {
//        System.out.println("Java 20 Features:");
//        // Pattern Matching for switch (Preview)
//        Object obj = "Hello";
//        switch (obj) {
//            case String s -> System.out.println("String: " + s);
//            default -> System.out.println("Not a string");
//        }
//
//        // Record Patterns (Preview)
//        System.out.println("Record Patterns introduced.");
//    }
//
//    public static void java21Features() {
//        System.out.println("Java 21 Features:");
//        // Virtual Threads
//        System.out.println("Virtual Threads finalized.");
//        // Example: Creating a virtual thread
//        Thread.startVirtualThread(() -> System.out.println("Running in a virtual thread"));
//
//        // Structured Concurrency
//        System.out.println("Structured Concurrency finalized.");
//        // Example: Using structured concurrency (hypothetical API)
//        // try (var scope = new StructuredTaskScope()) {
//        //     Future<String> future = scope.fork(() -> "Task result");
//        //     scope.join();
//        //     System.out.println(future.resultNow());
//        // }
//
//        // Pattern Matching for switch
//        System.out.println("Pattern Matching for switch finalized.");
//        // Example: Pattern matching in switch
//        Object obj = "Hello";
//        switch (obj) {
//            case String s -> System.out.println("String: " + s);
//            default -> System.out.println("Not a string");
//        }
//
//        // Record Patterns
//        System.out.println("Record Patterns finalized.");
//        // Example: Using record patterns
//        record Point(int x, int y) {}
//        Point point = new Point(1, 2);
//        if (point instanceof Point(int x, int y)) {
//            System.out.println("Point coordinates: " + x + ", " + y);
//        }
//
//        // String Templates
//        System.out.println("String Templates introduced.");
//        // Example: Using string templates (hypothetical syntax)
//        // String name = "World";
//        // String greeting = STR."Hello, \{name}!";
//        // System.out.println(greeting);
//
//        // Sequenced Collections
//        System.out.println("Sequenced Collections introduced.");
//        // Example: Using sequenced collections
//        java.util.List<String> sequencedList = java.util.List.of("a", "b", "c");
//        System.out.println(sequencedList);
//
//        // Unnamed Patterns and Variables
//        System.out.println("Unnamed Patterns and Variables introduced.");
//        // Example: Using unnamed patterns and variables
//        // if (obj instanceof String _) {
//        //     System.out.println("It's a string");
//        // }
//
//        // Foreign Function & Memory API
//        System.out.println("Foreign Function & Memory API introduced.");
//        // Example: Using foreign function & memory API (hypothetical API)
//        // MemorySegment segment = MemorySegment.allocateNative(100);
//        // segment.setAtIndex(ValueLayout.JAVA_INT, 0, 42);
//
//        // Vector API
//        System.out.println("Vector API introduced.");
//        // Example: Using vector API (hypothetical API)
//        // VectorSpecies<Integer> species = IntVector.SPECIES_256;
//        // IntVector vector = IntVector.fromArray(species, new int[]{1, 2, 3, 4}, 0);
//        // System.out.println(vector);
//    }
//}
