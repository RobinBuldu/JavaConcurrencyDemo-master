package concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorExample {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        Runnable job = () -> {
            String threadName = Thread.currentThread().getName();
            for (int i = 1; i <= 4; i++) {
                System.out.println(threadName + " processing part " + i);
                try { Thread.sleep(300); } catch (Exception e) {}
            }
            System.out.println(threadName + " finished its task.");
        };

        executor.submit(job);
        executor.submit(job);

        executor.shutdown();
    }
}
