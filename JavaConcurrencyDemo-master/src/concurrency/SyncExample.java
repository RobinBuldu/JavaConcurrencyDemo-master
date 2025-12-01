package concurrency;

public class SyncExample {

    static class Counter {
        private int value = 0;

        public synchronized void increment() {
            value++;
        }

        public int get() { return value; }
    }

    public static void main(String[] args) throws InterruptedException {

        Counter counter = new Counter();

        Runnable task = () -> {
            for (int i = 0; i < 10000; i++) {
                counter.increment();
                try { Thread.sleep(1); } catch (Exception e) {}
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Expected: 20000 -> Actual: " + counter.get());
    }
}
