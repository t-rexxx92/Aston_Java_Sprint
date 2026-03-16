package module4;

public class DeadLockExample {

    public static void main(String[] args) {

        String leftSock = "Левый носок";
        String rightSock = "Правый носок";

        Thread child = new Thread(() -> {
            synchronized (leftSock) {
                System.out.println("Ребенок взял левый носок");
                sleep(100);
                synchronized (rightSock) {
                    System.out.println("Ребенок пытается надеть правый носок");
                }
            }
        });

        Thread mom = new Thread(() -> {
            synchronized (rightSock) {
                System.out.println("Мама взяла правый носок");
                sleep(100);
                synchronized (leftSock) {
                    System.out.println("Мама пытается надеть левый носок");
                }
            }
        });

        child.start();
        mom.start();
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {}
    }
}