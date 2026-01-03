package com.smartlibrary;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // 1. Uygulama başlarken tabloları oluştur (yoksa)
        Database.createNewTables();

        // 2. Gerekli nesneleri oluştur
        Scanner scanner = new Scanner(System.in);
        BookRepository bookRepo = new BookRepository();
        StudentRepository studentRepo = new StudentRepository();
        LoanRepository loanRepo = new LoanRepository();

        System.out.println("-------------------------------------");
        System.out.println("  SMART LIBRARY SİSTEMİNE HOŞ GELDİNİZ");
        System.out.println("-------------------------------------");

        // 3. Sonsuz döngü ile menüyü sürekli göster
        while (true) {
            System.out.println("\nLütfen bir işlem seçiniz:");
            System.out.println("1. Kitap Ekle");
            System.out.println("2. Kitapları Listele");
            System.out.println("3. Öğrenci Ekle");
            System.out.println("4. Öğrencileri Listele");
            System.out.println("5. Kitap Ödünç Ver");
            System.out.println("6. Ödünç Listesini Görüntüle");
            System.out.println("7. Kitap Geri Teslim Al");
            System.out.println("0. Çıkış");
            System.out.print("Seçiminiz: ");

            int choice = -1;
            try {
                choice = scanner.nextInt();
                // Sayı girdikten sonra Enter'a basınca oluşan boşluğu temizlemek için:
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Lütfen sadece sayı giriniz!");
                scanner.nextLine(); // Hatalı girdiyi temizle
                continue;
            }

            switch (choice) {
                case 1:
                    // Kitap Ekle
                    System.out.print("Kitap Başlığı: ");
                    String title = scanner.nextLine();
                    System.out.print("Yazar: ");
                    String author = scanner.nextLine();
                    System.out.print("Yıl: ");
                    int year = scanner.nextInt();

                    Book newBook = new Book(title, author, year);
                    bookRepo.add(newBook);
                    break;

                case 2:
                    // Kitapları Listele
                    System.out.println("--- Kitap Listesi ---");
                    List<Book> books = bookRepo.getAll();
                    if (books.isEmpty()) {
                        System.out.println("Kayıtlı kitap yok.");
                    } else {
                        for (Book b : books) {
                            System.out.println(b);
                        }
                    }
                    break;

                case 3:
                    // Öğrenci Ekle
                    System.out.print("Öğrenci Adı: ");
                    String name = scanner.nextLine();
                    System.out.print("Bölümü: ");
                    String dept = scanner.nextLine();

                    Student newStudent = new Student(name, dept);
                    studentRepo.add(newStudent);
                    break;

                case 4:
                    // Öğrencileri Listele
                    System.out.println("--- Öğrenci Listesi ---");
                    List<Student> students = studentRepo.getAll();
                    for (Student s : students) {
                        System.out.println(s);
                    }
                    break;

                case 5:
                    // Ödünç Ver (Logic Kontrolü Burada)
                    System.out.print("Öğrenci ID: ");
                    int stuId = scanner.nextInt();
                    System.out.print("Kitap ID: ");
                    int bookId = scanner.nextInt();
                    scanner.nextLine(); // int sonrası temizlik

                    // Kontrol 1: Kitap zaten başkasında mı?
                    if (loanRepo.isBookCurrentlyBorrowed(bookId)) {
                        System.out.println("HATA: Bu kitap şu an başkasında, ödünç verilemez!");
                    } else {
                        System.out.print("Tarih (Örn: 2023-10-27): ");
                        String date = scanner.nextLine();

                        Loan newLoan = new Loan(bookId, stuId, date);
                        loanRepo.add(newLoan);
                    }
                    break;

                case 6:
                    // Ödünç Listesi
                    System.out.println("--- Ödünç İşlemleri ---");
                    List<Loan> loans = loanRepo.getAll();
                    for (Loan l : loans) {
                        System.out.println(l);
                    }
                    break;

                case 7:
                    // İade Al
                    System.out.print("İade Edilen Kitap ID: ");
                    int returnBookId = scanner.nextInt();
                    scanner.nextLine(); // Temizlik
                    System.out.print("İade Tarihi: ");
                    String returnDate = scanner.nextLine();

                    loanRepo.returnBook(returnBookId, returnDate);
                    break;

                case 0:
                    System.out.println("Sistemden çıkılıyor...");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Geçersiz seçim, tekrar deneyin.");
            }
        }
    }
}