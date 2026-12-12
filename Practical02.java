class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++)
            System.out.println("Thread class: " + i + " - " + getName());
    }
}

class MyTask implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++)
            System.out.println("Runnable: " + i + " - " + Thread.currentThread().getName());
    }
}

public class Practical02 {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        Thread t2 = new Thread(new MyTask());

        t1.start();
        t2.start();
    }
}
