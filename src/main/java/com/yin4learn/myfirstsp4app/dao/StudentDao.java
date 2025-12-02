package com.yin4learn.myfirstsp4app.dao;

import com.yin4learn.myfirstsp4app.model.Student;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentDao {
    private static String fetchAllStudentSql = "SELECT * FROM school.student ORDER BY student_number ASC";
    private static String insertStudentSql = "INSERT INTO school.student (student_number, name, marks) VALUES (?, ?, ?)";
    private static String fetchstudentById = "SELECT * FROM school.student WHERE student_number = ?";
    @Autowired
    private HikariDataSource dataSource;

    /**
     * Fetches all students from the database.
     * @return A list of Student objects.
     */
    public List<Student> getAllStudent() {
        List<Student> students = new ArrayList<>();
        // Using a try-with-resources statement to ensure that
        // each resource is closed at the end of the statement.
        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(fetchAllStudentSql)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student student = new Student();
                    // NOTE: You will need to update these lines to match the columns
                    // in your 'school.student' table and the fields in your 'Student' model.
                    student.setStudent_number(rs.getInt("student_number"));
                    student.setName(rs.getString("name"));
                    student.setMarks(rs.getInt("marks"));
                    students.add(student);
                }
            }
        } catch (SQLException e) {
            // In a real application, you should use a logger instead of printStackTrace
            e.printStackTrace();
        }
        return students;
    }

    /**
     * Inserts a new student into the database.
     * @param student The Student object to insert.
     * @return true if the student was added successfully, false otherwise.
     */
    public boolean addStudent(Student student) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(insertStudentSql)) {
            ps.setInt(1, student.getStudent_number());
            ps.setString(2, student.getName());
            ps.setInt(3, student.getMarks());
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Student getStudentById(int studentNumber) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(fetchstudentById))
        {
             ps.setInt(1, studentNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Student student = new Student();
                    student.setStudent_number(rs.getInt("student_number"));
                    student.setName(rs.getString("name"));
                    student.setMarks(rs.getInt("marks"));
                    return student;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
