package concurrency;

class Worker extends Thread {

    public Worker(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " - step " + i);
            try { Thread.sleep(400); } catch (Exception e) {}
        }
        System.out.println(getName() + " finished!");
    }
}

public class ThreadExample {
    public static void main(String[] args) {
        Worker t1 = new Worker("Thread-A");
        Worker t2 = new Worker("Thread-B");

        t1.start();
        t2.start();
    }
}
