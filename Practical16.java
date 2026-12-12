// Update DB_URL, DB_USER and DB_PASSWORD before running.
// MySQL Connector/J must be added to the project classpath.
import java.sql.*;


public class Practical16 {
    static final String URL = "jdbc:mysql://localhost:3306/java_practicals";
    static final String USER = "root";
    static final String PASSWORD = "Karman@29";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            con.setAutoCommit(false);

            try (PreparedStatement debit = con.prepareStatement(
                        "UPDATE Account SET balance = balance - ? WHERE id = ?");
                 PreparedStatement credit = con.prepareStatement(
                        "UPDATE Account SET balance = balance + ? WHERE id = ?")) {

                debit.setInt(1, 500); debit.setInt(2, 1);
                credit.setInt(1, 500); credit.setInt(2, 2);

                debit.executeUpdate();
                credit.executeUpdate();

                con.commit();
                System.out.println("Transaction successful.");
            } catch (SQLException e) {
                con.rollback();
                System.out.println("Transaction rolled back.");
                System.out.println("SQL State: " + e.getSQLState());
                System.out.println("Error Code: " + e.getErrorCode());
                System.out.println("Message: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
