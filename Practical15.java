// Update DB_URL, DB_USER and DB_PASSWORD before running.
// MySQL Connector/J must be added to the project classpath.
import java.sql.*;


public class Practical15 {
    static final String URL = "jdbc:mysql://localhost:3306/java_practicals";
    static final String USER = "root";
    static final String PASSWORD = "abcd29";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            DatabaseMetaData db = con.getMetaData();
            System.out.println("Database: " + db.getDatabaseProductName());
            System.out.println("Version: " + db.getDatabaseProductVersion());
            System.out.println("Driver: " + db.getDriverName());
            System.out.println("Driver version: " + db.getDriverVersion());

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM Student")) {
                ResultSetMetaData meta = rs.getMetaData();
                System.out.println("Columns: " + meta.getColumnCount());
                for (int i = 1; i <= meta.getColumnCount(); i++) {
                    System.out.println(meta.getColumnName(i) + " - " +
                            meta.getColumnTypeName(i));
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
