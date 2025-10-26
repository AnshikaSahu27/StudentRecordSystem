import java.sql.*;
import java.util.ArrayList;

public class StudentDBHelper {

    private Connection con;

    public StudentDBHelper() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            con = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databasename=Training;encrypt=false", "Am", "Anshika@12");
            createTable();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void createTable() {
        try (Statement st = con.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS students (" +
                    "id INTEGER PRIMARY KEY," +
                    "name TEXT," +
                    "course TEXT," +
                    "marks REAL)";
            st.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertStudent(Student s) {
        try (PreparedStatement ps = con.prepareStatement("INSERT INTO students VALUES (?,?,?,?)")) {
            ps.setInt(1, s.id);
            ps.setString(2, s.name);
            ps.setString(3, s.course);
            ps.setDouble(4, s.marks);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateStudent(int id, String name, String course, double marks) {
        try (PreparedStatement ps = con.prepareStatement("UPDATE students SET name=?, course=?, marks=? WHERE id=?")) {
            ps.setString(1, name);
            ps.setString(2, course);
            ps.setDouble(3, marks);
            ps.setInt(4, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(int id) {
        try (PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Student> getAllStudents() {
        ArrayList<Student> list = new ArrayList<>();
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM students")) {

            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getDouble("marks")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}


// CREATE TABLE students (
//     id INTEGER PRIMARY KEY,
//     name TEXT,
//     course TEXT,
//     marks REAL
// );

