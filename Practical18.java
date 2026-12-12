import java.util.*;

public class Practical18 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 2, 3, 2, 8, 10, 5, 1);

        System.out.println("Filter: " +
                numbers.stream().filter(n -> n > 4).toList());
        System.out.println("Map: " +
                numbers.stream().map(n -> n * 2).toList());
        System.out.println("Sorted: " +
                numbers.stream().sorted().toList());
        System.out.println("Distinct: " +
                numbers.stream().distinct().toList());
        System.out.println("Limit: " +
                numbers.stream().limit(3).toList());
        System.out.println("Skip: " +
                numbers.stream().skip(2).toList());
        System.out.println("Count: " + numbers.stream().count());
        System.out.println("Minimum: " + numbers.stream().min(Integer::compareTo).get());
        System.out.println("Maximum: " + numbers.stream().max(Integer::compareTo).get());
        System.out.println("First: " + numbers.stream().findFirst().get());
        System.out.println("Any number > 9: " + numbers.stream().anyMatch(n -> n > 9));
        System.out.println("Sum using reduce: " +
                numbers.stream().reduce(0, Integer::sum));

        int loopSum = 0;
        for (int n : numbers) loopSum += n;
        System.out.println("Sum using loop: " + loopSum);
    }
}
