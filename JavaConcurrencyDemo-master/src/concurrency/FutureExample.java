package concurrency;

import java.util.concurrent.*;

public class FutureExample {
    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<Integer> future = executor.submit(() -> {
            System.out.println("Task started...");
            Thread.sleep(1000);
            System.out.println("Task calculating result...");
            Thread.sleep(1000);
            return 42;
        });

        System.out.println("Main thread is free while task runs...");
        int result = future.get();

        System.out.println("Task result: " + result);

        executor.shutdown();
    }
}
