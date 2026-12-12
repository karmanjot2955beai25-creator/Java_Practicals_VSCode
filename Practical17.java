import java.util.*;
import java.util.function.*;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name; this.salary = salary;
    }

    public String toString() { return name + " " + salary; }
}

public class Practical17 {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Aman", 30000));
        employees.add(new Employee("Riya", 45000));
        employees.add(new Employee("Simran", 25000));

        employees.sort((a, b) -> a.salary - b.salary);
        System.out.println("Sorted employees:");
        employees.forEach(System.out::println);

        Predicate<Employee> highSalary = e -> e.salary > 30000;
        Function<Employee, String> getName = e -> e.name;
        Consumer<String> print = System.out::println;
        Supplier<Employee> newEmployee = () -> new Employee("New Employee", 20000);

        System.out.println("Salary above 30000:");
        for (Employee e : employees)
            if (highSalary.test(e)) print.accept(getName.apply(e));

        System.out.println("Generated: " + newEmployee.get());
    }
}
