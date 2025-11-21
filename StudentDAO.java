package StudentManagementSystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/student_management";
    private static final String USERNAME = "root";  // Update with your MySQL username
    private static final String PASSWORD = "21802510";  // Update with your MySQL password

    // Establish Connection
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    // CREATE: Add a new student
    public boolean addStudent(Student student) {
        String query = "INSERT INTO students (name, roll_no, father_name, gender, city, dob) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getRollNo());
            ps.setString(3, student.getFatherName());
            ps.setString(4, student.getGender());
            ps.setString(5, student.getCity());
            ps.setDate(6, student.getDob());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error Adding Student: " + e.getMessage());
            return false;
        }
    }

    // READ: Get All Students
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String query = "SELECT * FROM students";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(query); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Student student = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("roll_no"),
                        rs.getString("father_name"),
                        rs.getString("gender"),
                        rs.getString("city"),
                        rs.getDate("dob")
                );
                students.add(student);
            }
        } catch (SQLException e) {
            System.out.println("Error Retrieving Students: " + e.getMessage());
        }
        return students;
    }

    // UPDATE: Update student by Roll No
    public boolean updateStudent(String rollNo, Student updatedStudent) {
        String query = "UPDATE students SET name = ?, father_name = ?, gender = ?, city = ?, dob = ? WHERE roll_no = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, updatedStudent.getName());
            ps.setString(2, updatedStudent.getFatherName());
            ps.setString(3, updatedStudent.getGender());
            ps.setString(4, updatedStudent.getCity());
            ps.setDate(5, updatedStudent.getDob());
            ps.setString(6, rollNo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error Updating Student: " + e.getMessage());
            return false;
        }
    }

    // DELETE: Delete student by Roll No
    public boolean deleteStudent(String rollNo) {
        String query = "DELETE FROM students WHERE roll_no = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, rollNo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error Deleting Student: " + e.getMessage());
            return false;
        }
    }

    // Helper: Check if Roll No exists
    public boolean rollNoExists(String rollNo) {
        String query = "SELECT COUNT(*) FROM students WHERE roll_no = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, rollNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error Checking Roll No: " + e.getMessage());
        }
        return false;
    }
}