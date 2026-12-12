class Worker extends Thread {
    public void run() {
        try {
            Thread.sleep(1000);
            System.out.println("Worker is running");
        } catch (InterruptedException e) {
            System.out.println("Worker interrupted");
        }
    }
}

public class Practical04 {
    public static void main(String[] args) throws InterruptedException {
        Worker t = new Worker();

        System.out.println("New: " + t.getState());
        t.setDaemon(true);
        t.setPriority(Thread.MAX_PRIORITY);
        t.start();

        System.out.println("After start: " + t.getState());
        Thread.sleep(100);
        System.out.println("During sleep: " + t.getState());

        t.join();
        System.out.println("After completion: " + t.getState());
        System.out.println("Priority: " + t.getPriority());
        System.out.println("Daemon: " + t.isDaemon());
    }
}
