import java.util.concurrent.*;

public class Practical09 {
    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(3);

        Future<Integer> square = pool.submit(() -> 5 * 5);
        Future<Integer> sum = pool.submit(() -> 10 + 20);
        Future<Integer> factorial = pool.submit(() -> {
            int result = 1;
            for (int i = 1; i <= 5; i++) result *= i;
            return result;
        });

        try {
            System.out.println("Square: " + square.get());
            System.out.println("Sum: " + sum.get());
            System.out.println("Factorial: " + factorial.get());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            pool.shutdown();
        }

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        scheduler.schedule(() -> System.out.println("Scheduled task executed"),
                2, TimeUnit.SECONDS);
        scheduler.shutdown();
    }
}
