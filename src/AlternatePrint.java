public class AlternatePrint {

    public static void main(String[] args) {
        Printer printer = new Printer();

        Thread t1 = new Thread(printer::printOne);
        Thread t2 = new Thread(printer::printTwo);

        t1.start();
        t2.start();
    }

    static class Printer {
        private boolean turnOne = true;

        public synchronized void printOne() {
            while (true) {
                while (!turnOne) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                System.out.println("1");
                turnOne = false;
                notifyAll();
            }
        }

        public synchronized void printTwo() {
            while (true) {
                while (turnOne) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                System.out.println("2");
                turnOne = true;
                notifyAll();
            }
        }
    }
}
