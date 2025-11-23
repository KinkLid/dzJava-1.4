public class Deadlock {

    private static final Object LOCK_A = new Object();
    private static final Object LOCK_B = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (LOCK_A) {
                System.out.println("T1: захватил LOCK_A");
                sleep(100);

                System.out.println("T1: пытается захватить LOCK_B");
                synchronized (LOCK_B) {
                    System.out.println("T1: захватил LOCK_B");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (LOCK_B) {
                System.out.println("T2: захватил LOCK_B");
                sleep(100);

                System.out.println("T2: пытается захватить LOCK_A");
                synchronized (LOCK_A) {
                    System.out.println("T2: захватил LOCK_A");
                }
            }
        });

        t1.start();
        t2.start();
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
