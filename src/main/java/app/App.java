package app;

import dao.BookDao;
import dao.LoanDao;
import dao.StudentDao;
import entity.Book;
import entity.Loan;
import entity.Student;
import util.HibernateUtil;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * SmartLibrary2 - Ana Uygulama
 * ORM Tabanlı Akıllı Kütüphane Sistemi
 * 
 * @author İsmail Kerem Bayrakçı
 * @version 1.0
 */
public class App {

    private static final Scanner scanner = new Scanner(System.in);
    private static final BookDao bookDao = new BookDao();
    private static final StudentDao studentDao = new StudentDao();
    private static final LoanDao loanDao = new LoanDao();
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║       SmartLibrary2 - Akıllı Kütüphane Sistemi           ║");
        System.out.println("║              ORM Tabanlı Hibernate + SQLite              ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();

        boolean running = true;
        while (running) {
            showMenu();
            int choice = getIntInput("Seçiminiz: ");

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    listBooks();
                    break;
                case 3:
                    addStudent();
                    break;
                case 4:
                    listStudents();
                    break;
                case 5:
                    borrowBook();
                    break;
                case 6:
                    listLoans();
                    break;
                case 7:
                    returnBook();
                    break;
                case 0:
                    running = false;
                    System.out.println("\n✓ Programdan çıkılıyor. Hoşçakalın!");
                    break;
                default:
                    System.out.println("\n✗ Geçersiz seçim! Lütfen 0-7 arasında bir değer girin.");
            }
        }

        // Hibernate SessionFactory'yi kapat
        HibernateUtil.shutdown();
        scanner.close();
    }

    /**
     * Ana menüyü göster
     */
    private static void showMenu() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║            ANA MENÜ                  ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  1 - Kitap Ekle                      ║");
        System.out.println("║  2 - Kitapları Listele               ║");
        System.out.println("║  3 - Öğrenci Ekle                    ║");
        System.out.println("║  4 - Öğrencileri Listele             ║");
        System.out.println("║  5 - Kitap Ödünç Ver                 ║");
        System.out.println("║  6 - Ödünç Listesini Görüntüle       ║");
        System.out.println("║  7 - Kitap Geri Teslim Al            ║");
        System.out.println("║  0 - Çıkış                           ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    /**
     * 1 - Kitap Ekle
     */
    private static void addBook() {
        System.out.println("\n═══════════ KİTAP EKLE ═══════════");

        System.out.print("Kitap Başlığı: ");
        String title = scanner.nextLine();

        System.out.print("Yazar: ");
        String author = scanner.nextLine();

        int year = getIntInput("Yayın Yılı: ");

        Book book = new Book(title, author, year);
        bookDao.save(book);

        System.out.println("\n✓ Kitap başarıyla eklendi!");
        System.out.println("  ID: " + book.getId());
        System.out.println("  Durum: " + book.getStatus());
    }

    /**
     * 2 - Kitapları Listele
     */
    private static void listBooks() {
        System.out.println("\n═══════════ KİTAP LİSTESİ ═══════════");

        List<Book> books = bookDao.getAll();

        if (books.isEmpty()) {
            System.out.println("Henüz kayıtlı kitap bulunmamaktadır.");
            return;
        }

        System.out.println("┌─────┬────────────────────────────┬────────────────────┬──────┬───────────┐");
        System.out.println("│ ID  │ Başlık                     │ Yazar              │ Yıl  │ Durum     │");
        System.out.println("├─────┼────────────────────────────┼────────────────────┼──────┼───────────┤");

        for (Book book : books) {
            System.out.printf("│ %-3d │ %-26s │ %-18s │ %-4d │ %-9s │%n",
                    book.getId(),
                    truncate(book.getTitle(), 26),
                    truncate(book.getAuthor(), 18),
                    book.getYear(),
                    book.getStatus());
        }

        System.out.println("└─────┴────────────────────────────┴────────────────────┴──────┴───────────┘");
        System.out.println("Toplam: " + books.size() + " kitap");
    }

    /**
     * 3 - Öğrenci Ekle
     */
    private static void addStudent() {
        System.out.println("\n═══════════ ÖĞRENCİ EKLE ═══════════");

        System.out.print("Öğrenci Adı: ");
        String name = scanner.nextLine();

        System.out.print("Bölüm: ");
        String department = scanner.nextLine();

        Student student = new Student(name, department);
        studentDao.save(student);

        System.out.println("\n✓ Öğrenci başarıyla eklendi!");
        System.out.println("  ID: " + student.getId());
    }

    /**
     * 4 - Öğrencileri Listele
     */
    private static void listStudents() {
        System.out.println("\n═══════════ ÖĞRENCİ LİSTESİ ═══════════");

        List<Student> students = studentDao.getAll();

        if (students.isEmpty()) {
            System.out.println("Henüz kayıtlı öğrenci bulunmamaktadır.");
            return;
        }

        System.out.println("┌─────┬────────────────────────────┬────────────────────────────┐");
        System.out.println("│ ID  │ Ad Soyad                   │ Bölüm                      │");
        System.out.println("├─────┼────────────────────────────┼────────────────────────────┤");

        for (Student student : students) {
            System.out.printf("│ %-3d │ %-26s │ %-26s │%n",
                    student.getId(),
                    truncate(student.getName(), 26),
                    truncate(student.getDepartment(), 26));
        }

        System.out.println("└─────┴────────────────────────────┴────────────────────────────┘");
        System.out.println("Toplam: " + students.size() + " öğrenci");
    }

    /**
     * 5 - Kitap Ödünç Ver
     */
    private static void borrowBook() {
        System.out.println("\n═══════════ KİTAP ÖDÜNÇ VER ═══════════");

        // Önce mevcut öğrencileri ve kitapları göster
        listStudents();
        listBooks();

        int studentId = getIntInput("\nÖğrenci ID: ");
        int bookId = getIntInput("Kitap ID: ");

        // Öğrenciyi kontrol et
        Student student = studentDao.getById(studentId);
        if (student == null) {
            System.out.println("\n✗ Hata: Girilen ID ile öğrenci bulunamadı!");
            return;
        }

        // Kitabı kontrol et
        Book book = bookDao.getById(bookId);
        if (book == null) {
            System.out.println("\n✗ Hata: Girilen ID ile kitap bulunamadı!");
            return;
        }

        // Kitap durumunu kontrol et
        if ("BORROWED".equals(book.getStatus())) {
            System.out.println("\n✗ Hata: Bu kitap zaten ödünç verilmiş durumda!");
            System.out.println("  Kitap: " + book.getTitle());
            return;
        }

        // Ödünç tarihi
        LocalDate borrowDate = getDateInput("Ödünç Alma Tarihi (gg/aa/yyyy): ");

        // Ödünç kaydı oluştur
        Loan loan = new Loan(borrowDate, book, student);
        loanDao.save(loan);

        // Kitap durumunu güncelle
        book.setStatus("BORROWED");
        bookDao.update(book);

        System.out.println("\n✓ Kitap başarıyla ödünç verildi!");
        System.out.println("  Öğrenci: " + student.getName());
        System.out.println("  Kitap: " + book.getTitle());
        System.out.println("  Ödünç Tarihi: " + borrowDate.format(dateFormatter));
    }

    /**
     * 6 - Ödünç Listesini Görüntüle
     */
    private static void listLoans() {
        System.out.println("\n═══════════ ÖDÜNÇ LİSTESİ ═══════════");

        List<Loan> loans = loanDao.getAll();

        if (loans.isEmpty()) {
            System.out.println("Henüz kayıtlı ödünç işlemi bulunmamaktadır.");
            return;
        }

        System.out.println("┌─────┬────────────────────┬────────────────────┬────────────┬────────────┐");
        System.out.println("│ ID  │ Öğrenci            │ Kitap              │ Alış Tar.  │ İade Tar.  │");
        System.out.println("├─────┼────────────────────┼────────────────────┼────────────┼────────────┤");

        for (Loan loan : loans) {
            String returnDateStr = loan.getReturnDate() != null
                    ? loan.getReturnDate().format(dateFormatter)
                    : "---";

            System.out.printf("│ %-3d │ %-18s │ %-18s │ %-10s │ %-10s │%n",
                    loan.getId(),
                    truncate(loan.getStudent().getName(), 18),
                    truncate(loan.getBook().getTitle(), 18),
                    loan.getBorrowDate().format(dateFormatter),
                    returnDateStr);
        }

        System.out.println("└─────┴────────────────────┴────────────────────┴────────────┴────────────┘");
        System.out.println("Toplam: " + loans.size() + " ödünç kaydı");
    }

    /**
     * 7 - Kitap Geri Teslim Al
     */
    private static void returnBook() {
        System.out.println("\n═══════════ KİTAP GERİ TESLİM AL ═══════════");

        // Mevcut ödünç kayıtlarını göster
        listLoans();

        int loanId = getIntInput("\nİade edilecek Ödünç ID: ");

        // Ödünç kaydını kontrol et
        Loan loan = loanDao.getById(loanId);
        if (loan == null) {
            System.out.println("\n✗ Hata: Girilen ID ile ödünç kaydı bulunamadı!");
            return;
        }

        // Zaten iade edilmiş mi kontrol et
        if (loan.getReturnDate() != null) {
            System.out.println("\n✗ Hata: Bu kitap zaten iade edilmiş!");
            System.out.println("  İade Tarihi: " + loan.getReturnDate().format(dateFormatter));
            return;
        }

        // İade tarihi
        LocalDate returnDate = getDateInput("İade Tarihi (gg/aa/yyyy): ");

        // Ödünç kaydını güncelle
        loan.setReturnDate(returnDate);
        loanDao.update(loan);

        // Kitap durumunu güncelle
        Book book = loan.getBook();
        book.setStatus("AVAILABLE");
        bookDao.update(book);

        System.out.println("\n✓ Kitap başarıyla iade alındı!");
        System.out.println("  Kitap: " + book.getTitle());
        System.out.println("  Öğrenci: " + loan.getStudent().getName());
        System.out.println("  İade Tarihi: " + returnDate.format(dateFormatter));
    }

    /**
     * Kullanıcıdan integer değer al
     */
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("✗ Geçersiz sayı! Lütfen tekrar deneyin.");
            }
        }
    }

    /**
     * Kullanıcıdan tarih değeri al
     */
    private static LocalDate getDateInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                return LocalDate.parse(input, dateFormatter);
            } catch (DateTimeParseException e) {
                System.out.println("✗ Geçersiz tarih formatı! Lütfen gg/aa/yyyy formatında girin.");
            }
        }
    }

    /**
     * String'i belirtilen uzunlukta kes
     */
    private static String truncate(String str, int maxLength) {
        if (str == null)
            return "";
        if (str.length() <= maxLength)
            return str;
        return str.substring(0, maxLength - 3) + "...";
    }
}
