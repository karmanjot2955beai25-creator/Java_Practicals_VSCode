class SharedTasks {
    void showTask(String taskName) {
        System.out.println(Thread.currentThread().getName() + " is doing " + taskName);
        synchronized (this) {
            System.out.println(Thread.currentThread().getName() + " entered critical section");
            for (int i = 1; i <= 3; i++) System.out.println(taskName + " " + i);
        }
        System.out.println(Thread.currentThread().getName() + " left critical section");
    }
}

public class Practical06 {
    public static void main(String[] args) {
        SharedTasks shared = new SharedTasks();

        Thread t1 = new Thread(() -> shared.showTask("Task A"), "Thread A");
        Thread t2 = new Thread(() -> shared.showTask("Task B"), "Thread B");

        t1.start();
        t2.start();
    }
}
