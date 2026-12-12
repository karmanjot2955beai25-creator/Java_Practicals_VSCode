
import java.sql.*;


import java.util.ArrayList;

class StudentRecord {
    int id;
    String name;
    double marks;

    StudentRecord(int id, String name, double marks) {
        this.id = id; this.name = name; this.marks = marks;
    }

    public String toString() {
        return id + " " + name + " " + marks;
    }
}

public class Practical14 {
    static final String URL = "jdbc:mysql://localhost:3306/java_practicals";
    static final String USER = "root";
    static final String PASSWORD = "abcd29";

    public static void main(String[] args) {
        ArrayList<StudentRecord> list = new ArrayList<>();
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM Student")) {
            while (rs.next()) {
                list.add(new StudentRecord(rs.getInt("id"),
                        rs.getString("name"), rs.getDouble("marks")));
            }
            for (StudentRecord s : list) System.out.println(s);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
