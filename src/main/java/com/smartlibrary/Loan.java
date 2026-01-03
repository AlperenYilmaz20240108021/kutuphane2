package com.smartlibrary;

public class Loan {
    private int id;
    private int bookId;
    private int studentId;
    private String dateBorrowed;
    private String dateReturned; // Null olabilir (henüz dönmediyse)

    public Loan() {}

    // Yeni ödünç işlemi (ID yok, dönüş tarihi yok)
    public Loan(int bookId, int studentId, String dateBorrowed) {
        this.bookId = bookId;
        this.studentId = studentId;
        this.dateBorrowed = dateBorrowed;
        this.dateReturned = null;
    }

    // Veritabanından çekerken
    public Loan(int id, int bookId, int studentId, String dateBorrowed, String dateReturned) {
        this.id = id;
        this.bookId = bookId;
        this.studentId = studentId;
        this.dateBorrowed = dateBorrowed;
        this.dateReturned = dateReturned;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getDateBorrowed() { return dateBorrowed; }
    public void setDateBorrowed(String dateBorrowed) { this.dateBorrowed = dateBorrowed; }

    public String getDateReturned() { return dateReturned; }
    public void setDateReturned(String dateReturned) { this.dateReturned = dateReturned; }

    @Override
    public String toString() {
        return "Loan ID: " + id + " | Kitap ID: " + bookId + " | Öğrenci ID: " + studentId +
                " | Alış: " + dateBorrowed + " | Dönüş: " + (dateReturned == null ? "Teslim Edilmedi" : dateReturned);
    }
}