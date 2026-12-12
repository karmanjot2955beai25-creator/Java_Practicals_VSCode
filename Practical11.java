


import java.util.Scanner;

public class Practical11 {
    static final String URL = "jdbc:mysql://localhost:3306/java_practicals";
    static final String USER = "root";
    static final String PASSWORD = "abcd29";

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in);
             Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = con.createStatement()) {

            st.executeUpdate("CREATE TABLE IF NOT EXISTS Student (" +
                    "id INT PRIMARY KEY, name VARCHAR(50), course VARCHAR(50), marks INT)");

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter course: ");
            String course = sc.nextLine();
            System.out.print("Enter marks: ");
            int marks = sc.nextInt();

            int inserted = st.executeUpdate("INSERT INTO Student VALUES (" +
                    id + ", '" + name.replace("'", "''") + "', '" +
                    course.replace("'", "''") + "', " + marks + ")");
            System.out.println("Inserted rows: " + inserted);

            int updated = st.executeUpdate("UPDATE Student SET marks = marks + 1 WHERE id = " + id);
            System.out.println("Updated rows: " + updated);

            try (ResultSet rs = st.executeQuery("SELECT * FROM Student")) {
                while (rs.next())
                    System.out.println(rs.getInt("id") + " " + rs.getString("name") +
                            " " + rs.getString("course") + " " + rs.getInt("marks"));
            }

            int deleted = st.executeUpdate("DELETE FROM Student WHERE id = -1");
            System.out.println("Deleted rows: " + deleted);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
