import java.io.*;
import java.util.*;

class Box<T> {
    private T value;
    void store(T value) { this.value = value; }
    T get() { return value; }
}

public class Practical20 {
    public static void main(String[] args) {
        Box<String> textBox = new Box<>();
        textBox.store("Hello Java");
        System.out.println("Generic Box: " + textBox.get());

        ArrayList<String> students = new ArrayList<>();

        // Create a small input file for this demonstration.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("students.csv"))) {
            writer.write("1,Aman,85");
            writer.newLine();
            writer.write("2,Riya,92");
            writer.newLine();
            writer.write("3,Karan,70");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // Read and validate records.
        try (BufferedReader reader = new BufferedReader(new FileReader("students.csv"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    try {
                        Integer.parseInt(parts[0]);
                        Integer.parseInt(parts[2]);
                        students.add(line);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid record: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // Search and update one record.
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).startsWith("2,")) {
                students.set(i, "2,Riya,95");
            }
        }

        System.out.println("Updated records:");
        for (String s : students) System.out.println(s);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("updated_students.csv"))) {
            for (String s : students) {
                writer.write(s);
                writer.newLine();
            }
            System.out.println("Saved to updated_students.csv");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
