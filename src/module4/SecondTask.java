package module4;

import java.util.concurrent.Semaphore;

public class SecondTask {
    private static final Semaphore semaphore1 = new Semaphore(1);
    private static final Semaphore semaphore2 = new Semaphore(0);

    public static void main(String[] args) {

        Thread thread1 = new Thread(() -> {
            while (true) {
                try {
                    semaphore1.acquire();
                    System.out.print("\n1");
                    semaphore2.release();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            while (true) {
                try {
                    semaphore2.acquire();
                    System.out.print("\n2");
                    semaphore1.release();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        thread1.start();
        thread2.start();

        try {
            Thread.sleep(10000);
        } catch (Exception e) {}

        thread1.interrupt();
        thread2.interrupt();
        System.out.println("\n\nКонец.");
        System.exit(0);
    }
}
