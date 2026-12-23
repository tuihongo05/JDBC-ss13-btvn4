package entity;

import database.Database;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentManagement {
    // 1. Lay tat ca sinh vien
    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "{CALL get_all_students()}";
        try (
                Connection conn = Database.openConnection();
                CallableStatement cs = conn.prepareCall(sql);
                ResultSet rs = cs.executeQuery()
        ) {
            while (rs.next()) {
                Student student = mapStudent(rs);
                students.add(student);
            }
        }
        return students;
    }

    // 2. Them sinh vien
    public void addStudent(String fullName,
                           LocalDate dateOfBirth,
                           String email) throws SQLException {
        String sql = "{CALL add_student(?, ?, ?)}";
        try (
                Connection conn = Database.openConnection();
                CallableStatement cs = conn.prepareCall(sql)
        ) {
            cs.setString(1, fullName);
            cs.setDate(2, Date.valueOf(dateOfBirth));
            cs.setString(3, email);
            cs.execute();
        }
    }

    // 3. Cap nhat sinh vien
    public void updateStudent(int id,
                              String fullName,
                              LocalDate dateOfBirth,
                              String email) throws SQLException {
        String sql = "{CALL update_student(?, ?, ?, ?)}";
        try (
                Connection conn = Database.openConnection();
                CallableStatement cs = conn.prepareCall(sql)
        ) {
            cs.setInt(1, id);
            cs.setString(2, fullName);
            cs.setDate(3, Date.valueOf(dateOfBirth));
            cs.setString(4, email);
            cs.execute();
        }
    }

    // 4. Tim sinh vien theo ID
    public Student findStudentById(int id) throws SQLException {
        String sql = "{CALL find_student_by_id(?)}";
        try (
                Connection conn = Database.openConnection();
                CallableStatement cs = conn.prepareCall(sql)
        ) {
            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) {
                    return mapStudent(rs);
                }
            }
        }
        return null;
    }

    // 5. Xoa sinh vien theo ID
    public void deleteStudent(int id) throws SQLException {
        String sql = "{CALL delete_student(?)}";
        try (
                Connection conn = Database.openConnection();
                CallableStatement cs = conn.prepareCall(sql)
        ) {
            cs.setInt(1, id);
            cs.execute();
        }
    }

    // Chuyen ResultSet thanh Student
    private Student mapStudent(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("student_id"),
                rs.getString("full_name"),
                rs.getDate("date_of_birth").toLocalDate(),
                rs.getString("email")
        );
    }
}
