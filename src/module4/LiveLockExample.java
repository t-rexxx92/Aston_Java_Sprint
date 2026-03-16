package module4;

import java.util.concurrent.CyclicBarrier;

public class LiveLockExample {

    static volatile boolean aIsActive = true;
    static volatile boolean bIsActive = true;
    static CyclicBarrier barrier = new CyclicBarrier(2);

    public static void main(String[] args) {

        Thread person1 = new Thread(() -> {
            try {
                barrier.await();
                for (int i = 0; i < 20; i++) {

                    System.out.println("Человек №1: Я могу пройти?");

                    if (bIsActive) {
                        System.out.println("Человек №1: другой человек хочет пройти, я уступлю...");
                        aIsActive = false;
                    } else {
                        System.out.println("Человек №1: Я наконец-то прошел.");
                        return;
                    }
                    aIsActive = true;
                    System.out.println("Человек №1 снова готов идти.");
                    Thread.sleep(200);
                }
            } catch (Exception e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Человек №1: live lock");
        });

        Thread person2 = new Thread(() -> {
            try {
                barrier.await();
                for (int i = 0; i < 20; i++) {

                    System.out.println("Человек №2: Я могу пройти?");

                    if (aIsActive) {
                        System.out.println("Человек №2: другой человек хочет пройти, я уступлю...");
                        bIsActive = false;
                    } else {
                        System.out.println("Человек №2: Я наконец-то прошел.");
                        return;
                    }
                    bIsActive = true;
                    System.out.println("Человек №2 снова готов идти.");
                    Thread.sleep(200);
                }
            } catch (Exception e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Человек №2: live lock");
        });

        person1.start();
        person2.start();

        try {
            Thread.sleep(3000);
        } catch (Exception e) {}

        System.out.println("\nПрошло 5 секунд...");
        System.out.println("Человек №1 активен? " + aIsActive);
        System.out.println("Человек №2 активен? " + bIsActive);
        if (bIsActive &&  aIsActive) {
            System.out.println("\nLIVELOCK! Оба уступают друг другу.");
        }
        System.exit(0);
    }
}