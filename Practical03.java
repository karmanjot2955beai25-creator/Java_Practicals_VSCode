class Task extends Thread {
    public void run() {
        try {
            System.out.println(getName() + " is sleeping");
            Thread.sleep(2000);
            System.out.println(getName() + " finished");
        } catch (InterruptedException e) {
            System.out.println(getName() + " was interrupted");
        }
    }
}

public class Practical03 {
    public static void main(String[] args) throws InterruptedException {
        Task t1 = new Task();
        Task t2 = new Task();
        Task t3 = new Task();

        t1.setName("Thread 1");
        t2.setName("Thread 2");
        t3.setName("Thread 3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        System.out.println("Thread 1 completed; main continues");

        t2.interrupt();
        t3.join();
        System.out.println("All tasks completed");
    }
}
