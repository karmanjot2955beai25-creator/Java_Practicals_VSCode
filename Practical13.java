
import java.sql.*;


import java.util.Scanner;

public class Practical13 {
    static final String URL = "jdbc:mysql://localhost:3306/java_practicals";
    static final String USER = "root";
    static final String PASSWORD = "abcd29";

    public static void main(String[] args) {
        String create = "CREATE TABLE IF NOT EXISTS Student (" +
                "id INT PRIMARY KEY, name VARCHAR(50), course VARCHAR(50), marks INT)";

        try (Scanner sc = new Scanner(System.in);
             Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = con.createStatement()) {
            st.executeUpdate(create);

            while (true) {
                System.out.println("\n1 Add  2 Display  3 Search  4 Update  5 Delete  6 Exit");
                System.out.print("Choice: ");
                int choice = sc.nextInt();

                if (choice == 6) break;

                if (choice == 1) {
                    System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Name: "); String name = sc.nextLine();
                    System.out.print("Course: "); String course = sc.nextLine();
                    System.out.print("Marks: "); int marks = sc.nextInt();
                    try (PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO Student VALUES (?, ?, ?, ?)")) {
                        ps.setInt(1, id); ps.setString(2, name);
                        ps.setString(3, course); ps.setInt(4, marks);
                        ps.executeUpdate();
                    }
                    System.out.println("Student added.");
                } else if (choice == 2) {
                    try (ResultSet rs = st.executeQuery("SELECT * FROM Student")) {
                        while (rs.next())
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                                    " " + rs.getString(3) + " " + rs.getInt(4));
                    }
                } else if (choice == 3) {
                    System.out.print("ID: "); int id = sc.nextInt();
                    try (PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM Student WHERE id = ?")) {
                        ps.setInt(1, id);
                        try (ResultSet rs = ps.executeQuery()) {
                            if (rs.next()) System.out.println(rs.getInt(1) + " " + rs.getString(2));
                            else System.out.println("Not found.");
                        }
                    }
                } else if (choice == 4) {
                    System.out.print("ID: "); int id = sc.nextInt();
                    System.out.print("New marks: "); int marks = sc.nextInt();
                    try (PreparedStatement ps = con.prepareStatement(
                            "UPDATE Student SET marks = ? WHERE id = ?")) {
                        ps.setInt(1, marks); ps.setInt(2, id);
                        System.out.println("Updated: " + ps.executeUpdate());
                    }
                } else if (choice == 5) {
                    System.out.print("ID: "); int id = sc.nextInt();
                    try (PreparedStatement ps = con.prepareStatement(
                            "DELETE FROM Student WHERE id = ?")) {
                        ps.setInt(1, id);
                        System.out.println("Deleted: " + ps.executeUpdate());
                    }
                } else {
                    System.out.println("Invalid choice.");
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
