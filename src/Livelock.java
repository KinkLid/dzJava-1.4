public class Livelock {

    public static void main(String[] args) {
        Worker worker1 = new Worker("Работник 1", true);
        Worker worker2 = new Worker("Работник 2", true);

        SharedResource resource = new SharedResource(worker1);

        Thread t1 = new Thread(() -> worker1.work(resource, worker2));
        Thread t2 = new Thread(() -> worker2.work(resource, worker1));

        t1.start();
        t2.start();
    }

    static class SharedResource {
        private Worker owner;

        public SharedResource(Worker owner) {
            this.owner = owner;
        }

        public synchronized Worker getOwner() {
            return owner;
        }

        public synchronized void setOwner(Worker owner) {
            this.owner = owner;
        }
    }

    static class Worker {
        private final String name;
        private volatile boolean active;

        public Worker(String name, boolean active) {
            this.name = name;
            this.active = active;
        }

        public String getName() {
            return name;
        }

        public boolean isActive() {
            return active;
        }

        public void work(SharedResource resource, Worker other) {
            while (active) {
                if (resource.getOwner() != this) {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    continue;
                }

                if (other.isActive()) {
                    System.out.println(name + ": вижу, что " + other.getName() +
                            " тоже хочет работать, уступаю ресурс");
                    resource.setOwner(other);
                    continue;
                }

                System.out.println(name + ": выполняю работу!");
                active = false;
                resource.setOwner(other);
            }
        }
    }
}
