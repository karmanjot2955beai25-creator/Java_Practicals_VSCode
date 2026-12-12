import java.util.*;

class Student {
    int rollNo;
    String name;
    int marks;

    Student(int rollNo, String name, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return rollNo + " " + name + " " + marks;
    }
}

public class Practical01 {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        HashMap<Integer, Student> map = new HashMap<>();
        HashSet<Integer> ids = new HashSet<>();

        students.add(new Student(1, "Aman", 85));
        students.add(new Student(2, "Riya", 92));

        for (Student s : students) {
            ids.add(s.rollNo);
            map.put(s.rollNo, s);
        }

        System.out.println("All students:");
        for (Student s : students) System.out.println(s);

        System.out.println("Search roll 1: " + map.get(1));

        students.get(0).marks = 90;
        students.removeIf(s -> s.rollNo == 2);

        students.sort((a, b) -> b.marks - a.marks);
        System.out.println("After update, delete and sorting:");
        for (Student s : students) System.out.println(s);

        System.out.println("Unique IDs: " + ids);
    }
}
