import java.util.*;
import java.util.stream.Collectors;

class Student {
    String name;
    String department;
    double marks;

    Student(String name, String department, double marks) {
        this.name = name; this.department = department; this.marks = marks;
    }

    public String toString() { return name + " " + department + " " + marks; }
}

public class Practical19 {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Aman", "CSE", 85),
                new Student("Riya", "AI", 92),
                new Student("Karan", "CSE", 42),
                new Student("Simran", "AI", 76));

        System.out.println("List: " + students.stream().collect(Collectors.toList()));
        System.out.println("Departments: " +
                students.stream().map(s -> s.department).collect(Collectors.toSet()));
        System.out.println("Names: " +
                students.stream().map(s -> s.name).collect(Collectors.joining(", ")));
        System.out.println("Group by department: " +
                students.stream().collect(Collectors.groupingBy(s -> s.department)));
        System.out.println("Pass/fail: " +
                students.stream().collect(Collectors.partitioningBy(s -> s.marks >= 50)));
        System.out.println("Count: " + students.stream().count());
        System.out.println("Marks summary: " +
                students.stream().collect(Collectors.summarizingDouble(s -> s.marks)));
    }
}
