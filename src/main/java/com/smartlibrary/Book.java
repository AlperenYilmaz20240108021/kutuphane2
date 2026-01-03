package com.smartlibrary;

public class Book {
    private int id;
    private String title;
    private String author;
    private int year;

    // Boş Constructor (Bazen kütüphaneler ihtiyaç duyar)
    public Book() {}

    // Yeni kayıt eklerken (ID yok, çünkü veritabanı verecek)
    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    // Veritabanından veri çekerken (ID belli)
    public Book(int id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    // Getter ve Setter Metotları (Private değişkenlere erişim için)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    // Listelerken nesneyi direkt yazdırabilmek için toString metodunu eziyoruz
    @Override
    public String toString() {
        return "ID: " + id + " | " + title + " - " + author + " (" + year + ")";
    }
}