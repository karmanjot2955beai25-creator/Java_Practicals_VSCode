
import java.sql.*;


public class Practical12 {
    static final String URL = "jdbc:mysql://localhost:3306/java_practicals";
    static final String USER = "root";
    static final String PASSWORD = "abcd29";

    public static void main(String[] args) {
        String insert = "INSERT INTO Student(id, name, course, marks) VALUES (?, ?, ?, ?)";
        String search = "SELECT * FROM Student WHERE id = ?";
        String update = "UPDATE Student SET marks = ? WHERE id = ?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            try (PreparedStatement ps = con.prepareStatement(insert)) {
                ps.setInt(1, 2);
                ps.setString(2, "Riya");
                ps.setString(3, "CSE");
                ps.setInt(4, 91);
                System.out.println("Inserted rows: " + ps.executeUpdate());
            }

            try (PreparedStatement ps = con.prepareStatement(search)) {
                ps.setInt(1, 2);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next())
                        System.out.println(rs.getInt("id") + " " + rs.getString("name"));
                }
            }

            try (PreparedStatement ps = con.prepareStatement(update)) {
                ps.setInt(1, 95);
                ps.setInt(2, 2);
                System.out.println("Updated rows: " + ps.executeUpdate());
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
