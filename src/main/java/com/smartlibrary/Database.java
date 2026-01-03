package com.smartlibrary;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    // Veritabanı dosyasının adı. Proje klasöründe oluşacaktır.
    private static final String DB_URL = "jdbc:sqlite:library.db";

    // Bağlantıyı kuran metod
    public static Connection connect() {
        Connection conn = null;
        try {
            // SQLite bağlantısını oluştur
            conn = DriverManager.getConnection(DB_URL);
            // System.out.println("Veritabanına bağlandı."); // Kontrol için açılabilir
        } catch (SQLException e) {
            System.out.println("Bağlantı hatası: " + e.getMessage());
        }
        return conn;
    }

    // Tabloları oluşturan metod
    public static void createNewTables() {
        // SQL Komutları: Kitaplar, Öğrenciler ve Ödünç işlemleri için

        String sqlBooks = "CREATE TABLE IF NOT EXISTS books (\n"
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + " title TEXT,\n"
                + " author TEXT,\n"
                + " year INTEGER\n"
                + ");";

        String sqlStudents = "CREATE TABLE IF NOT EXISTS students (\n"
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + " name TEXT,\n"
                + " department TEXT\n"
                + ");";

        String sqlLoans = "CREATE TABLE IF NOT EXISTS loans (\n"
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + " bookId INTEGER,\n"
                + " studentId INTEGER,\n"
                + " dateBorrowed TEXT,\n"
                + " dateReturned TEXT\n" // Geri getirilmediyse NULL kalabilir
                + ");";

        // Bağlantıyı açıp komutları çalıştırıyoruz
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {

            // Tabloları tek tek oluştur
            stmt.execute(sqlBooks);
            stmt.execute(sqlStudents);
            stmt.execute(sqlLoans);

            System.out.println("Veritabanı ve tablolar kontrol edildi/oluşturuldu.");

        } catch (SQLException e) {
            System.out.println("Tablo oluşturma hatası: " + e.getMessage());
        }
    }
}