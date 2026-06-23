import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    public void addStudent(Student s) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students(name, department, marks) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, s.name);
            ps.setString(2, s.department);
            ps.setInt(3, s.marks);

            ps.executeUpdate();

            System.out.println("Student Added Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void viewStudents() {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Marks: " + rs.getInt("marks"));
                System.out.println("-------------------");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void updateMarks(int id, int marks) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE students SET marks = ? WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, marks);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Marks Updated Successfully");
            } else {
                System.out.println("Student ID Not Found");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deleteStudent(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM students WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully");
            } else {
                System.out.println("Student ID Not Found");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}