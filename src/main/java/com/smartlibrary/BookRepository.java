package com.smartlibrary;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {

    // 1. TÜM KİTAPLARI GETİR (READ)
    public List<Book> getAll() {
        List<Book> bookList = new ArrayList<>();
        String sql = "SELECT * FROM books";

        // try-with-resources yapısı: Bağlantıyı işlem bitince otomatik kapatır
        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            // Satır satır verileri oku
            while (rs.next()) {
                Book book = new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("year")
                );
                bookList.add(book);
            }

        } catch (SQLException e) {
            System.out.println("Kitapları listelerken hata: " + e.getMessage());
        }
        return bookList;
    }

    // 2. YENİ KİTAP EKLE (CREATE)
    public void add(Book book) {
        String sql = "INSERT INTO books(title, author, year) VALUES(?, ?, ?)";

        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getYear());
            pstmt.executeUpdate();

            System.out.println("Kitap başarıyla eklendi: " + book.getTitle());

        } catch (SQLException e) {
            System.out.println("Kitap ekleme hatası: " + e.getMessage());
        }
    }

    // 3. ID'YE GÖRE KİTAP BUL (Ödünç verirken lazım olacak)
    public Book getById(int id) {
        String sql = "SELECT * FROM books WHERE id = ?";
        Book book = null;

        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                book = new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("year")
                );
            }

        } catch (SQLException e) {
            System.out.println("Kitap bulma hatası: " + e.getMessage());
        }
        return book;
    }

    // Proje isterlerinde delete/update var ama menüde yok.
    // İleride gerekirse buraya eklenebilir.
}
