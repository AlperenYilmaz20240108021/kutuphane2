package com.smartlibrary;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoanRepository {

    // 1. ÖDÜNÇ VERME İŞLEMİ (Ekleme)
    public void add(Loan loan) {
        String sql = "INSERT INTO loans(bookId, studentId, dateBorrowed) VALUES(?, ?, ?)";

        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, loan.getBookId());
            pstmt.setInt(2, loan.getStudentId());
            pstmt.setString(3, loan.getDateBorrowed());
            pstmt.executeUpdate();

            System.out.println("Kitap başarıyla ödünç verildi.");

        } catch (SQLException e) {
            System.out.println("Ödünç verme hatası: " + e.getMessage());
        }
    }

    // 2. TÜM GEÇMİŞİ LİSTELEME
    public List<Loan> getAll() {
        List<Loan> loanList = new ArrayList<>();
        String sql = "SELECT * FROM loans";

        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // dateReturned null gelebilir, bu normaldir
                String dateReturned = rs.getString("dateReturned");

                Loan loan = new Loan(
                        rs.getInt("id"),
                        rs.getInt("bookId"),
                        rs.getInt("studentId"),
                        rs.getString("dateBorrowed"),
                        dateReturned
                );
                loanList.add(loan);
            }

        } catch (SQLException e) {
            System.out.println("Ödünç listesi hatası: " + e.getMessage());
        }
        return loanList;
    }

    // 3. KİTAP ŞU AN BAŞKASINDA MI KONTROLÜ
    // Mantık: Kitap ID'si bu olan VE geri dönüş tarihi NULL olan bir kayıt var mı?
    public boolean isBookCurrentlyBorrowed(int bookId) {
        String sql = "SELECT id FROM loans WHERE bookId = ? AND dateReturned IS NULL";

        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, bookId);
            ResultSet rs = pstmt.executeQuery();

            // Eğer bir kayıt dönerse (rs.next() true ise), kitap dışarıdadır.
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 4. KİTAP İADE ALMA (Update)
    // Mantık: Kitap ID'si bu olan ve henüz kapanmamış (NULL) kaydı bul ve tarihi güncelle.
    public void returnBook(int bookId, String returnDate) {
        String sql = "UPDATE loans SET dateReturned = ? WHERE bookId = ? AND dateReturned IS NULL";

        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, returnDate);
            pstmt.setInt(2, bookId);

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                System.out.println("Kitap başarıyla teslim alındı.");
            } else {
                System.out.println("Hata: Bu kitap şu an ödünçte görünmüyor veya ID yanlış.");
            }

        } catch (SQLException e) {
            System.out.println("İade alma hatası: " + e.getMessage());
        }
    }
}
