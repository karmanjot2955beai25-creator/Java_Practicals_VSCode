
import java.sql.*;


public class Practical10 {
    static final String DB_URL = "jdbc:mysql://localhost:3306/java_practicals";
    static final String DB_USER = "root";
    static final String DB_PASSWORD = "abcd29";

    public static void main(String[] args) {
        String create = "CREATE TABLE IF NOT EXISTS Student (" +
                "id INT PRIMARY KEY, name VARCHAR(50), course VARCHAR(50), marks INT)";
        String insert = "INSERT INTO Student VALUES (1, 'Aman', 'CSE', 85)";
        String select = "SELECT * FROM Student";

        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement st = con.createStatement()) {
            st.executeUpdate(create);
            st.executeUpdate(insert);
            try (ResultSet rs = st.executeQuery(select)) {
                while (rs.next())
                    System.out.println(rs.getInt("id") + " " + rs.getString("name") +
                            " " + rs.getString("course") + " " + rs.getInt("marks"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
