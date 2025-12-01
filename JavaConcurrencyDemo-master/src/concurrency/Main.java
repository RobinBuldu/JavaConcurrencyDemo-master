package concurrency;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Java Concurrency Demo ---");
            System.out.println("1) Thread Example");
            System.out.println("2) ExecutorService Example");
            System.out.println("3) Synchronization Example");
            System.out.println("4) Future & Callable Example");
            System.out.println("0) Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    ThreadExample.main(null);
                    break;
                case 2:
                    ExecutorExample.main(null);
                    break;
                case 3:
                    SyncExample.main(null);
                    break;
                case 4:
                    FutureExample.main(null);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
