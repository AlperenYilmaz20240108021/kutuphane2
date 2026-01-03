package com.smartlibrary;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {

    // 1. TÜM ÖĞRENCİLERİ GETİR
    public List<Student> getAll() {
        List<Student> studentList = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Student student = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department")
                );
                studentList.add(student);
            }

        } catch (SQLException e) {
            System.out.println("Öğrenci listeleme hatası: " + e.getMessage());
        }
        return studentList;
    }

    // 2. YENİ ÖĞRENCİ EKLE
    public void add(Student student) {
        String sql = "INSERT INTO students(name, department) VALUES(?, ?)";

        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getDepartment());
            pstmt.executeUpdate();

            System.out.println("Öğrenci başarıyla eklendi: " + student.getName());

        } catch (SQLException e) {
            System.out.println("Öğrenci ekleme hatası: " + e.getMessage());
        }
    }

    // 3. ID'YE GÖRE ÖĞRENCİ BUL
    public Student getById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        Student student = null;

        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                student = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department")
                );
            }

        } catch (SQLException e) {
            System.out.println("Öğrenci bulma hatası: " + e.getMessage());
        }
        return student;
    }
}