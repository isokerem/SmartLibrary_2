# SmartLibrary2 - ORM Tabanlı Akıllı Kütüphane Sistemi

## 📋 Öğrenci Bilgileri

| Alan | Bilgi |
|------|-------|
| **Ad – Soyad** | İsmail Kerem Bayrakçı |
| **Öğrenci Numarası** | 20230108048 |


---

## 📖 Proje Hakkında

SmartLibrary2, bir üniversite kütüphanesinin kitap ve ödünç işlemlerini yönetmek için geliştirilmiş **ORM tabanlı** bir masaüstü konsol uygulamasıdır. Proje, Hibernate ORM kullanarak veritabanı işlemlerini gerçekleştirir ve JDBC kodları doğrudan yazılmadan, tamamen ORM katmanı üzerinden çalışır.

### 🎯 Amaç

Bu projenin amacı:
- **Nesneye Yönelik Programlama (OOP)** prensiplerini uygulamak
- **ORM (Object Relational Mapping)** mantığını kavramak
- **Hibernate** ile veritabanı işlemlerini gerçekleştirmek
- **Entity – Relationship** yapılarını kullanmak
- **CRUD** operasyonlarını implement etmek

---

## 🛠️ Kullanılan Teknolojiler

| Teknoloji | Versiyon | Açıklama |
|-----------|----------|----------|
| Java | 11+ | Ana programlama dili |
| Hibernate ORM | 5.6.15 | ORM Framework |
| SQLite | 3.42.0 | Veritabanı |
| Maven | 3.x | Bağımlılık yönetimi |

---

## 📁 Proje Yapısı

```
SmartLibrary_2/
│
├── src/
│   └── main/
│       ├── java/
│       │   ├── entity/
│       │   │   ├── Book.java          # Kitap entity
│       │   │   ├── Student.java       # Öğrenci entity
│       │   │   └── Loan.java          # Ödünç alma entity
│       │   ├── dao/
│       │   │   ├── BookDao.java       # Kitap DAO
│       │   │   ├── StudentDao.java    # Öğrenci DAO
│       │   │   └── LoanDao.java       # Ödünç DAO
│       │   ├── util/
│       │   │   └── HibernateUtil.java # Session Factory
│       │   └── app/
│       │       └── App.java           # Ana uygulama
│       └── resources/
│           └── hibernate.cfg.xml      # Hibernate config
│
├── pom.xml                            # Maven bağımlılıkları
└── README.md                          # Bu dosya
```

---

## 🧱 Entity Sınıfları

### 1️⃣ Book (Kitap)

```java
@Entity
@Table(name = "books")
public class Book {
    private int id;
    private String title;
    private String author;
    private int year;
    private String status; // AVAILABLE / BORROWED
}
```

### 2️⃣ Student (Öğrenci)

```java
@Entity
@Table(name = "students")
public class Student {
    private int id;
    private String name;
    private String department;
    
    @OneToMany(mappedBy = "student")
    private List<Loan> loans; // Bir öğrencinin birden fazla ödünç kaydı
}
```

### 3️⃣ Loan (Ödünç Alma)

```java
@Entity
@Table(name = "loans")
public class Loan {
    private int id;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    
    @OneToOne
    private Book book;      // Bir kitap bir ödünç kaydına
    
    @ManyToOne
    private Student student; // Birden fazla ödünç bir öğrenciye
}
```

---

## 🔗 Entity İlişkileri

| İlişki | Tür | Açıklama |
|--------|-----|----------|
| Student → Loan | @OneToMany | Bir öğrenci birden fazla kitap ödünç alabilir |
| Loan → Student | @ManyToOne | Birden fazla ödünç kaydı bir öğrenciye ait |
| Loan → Book | @OneToOne | Bir ödünç kaydı bir kitaba bağlı |

---

## 🗄️ DAO Katmanı

Her entity için ayrı DAO sınıfı oluşturulmuştur. Her DAO'da bulunan metotlar:

| Metot | Açıklama |
|-------|----------|
| `save()` | Yeni kayıt ekle |
| `update()` | Kayıt güncelle |
| `delete()` | Kayıt sil |
| `getById()` | ID'ye göre getir |
| `getAll()` | Tüm kayıtları getir |

**Önemli:** Tüm DAO işlemleri Hibernate `Session` ve `Transaction` kullanılarak gerçekleştirilmektedir.

---

## 📋 Konsol Menüsü

```
╔══════════════════════════════════════╗
║            ANA MENÜ                  ║
╠══════════════════════════════════════╣
║  1 - Kitap Ekle                      ║
║  2 - Kitapları Listele               ║
║  3 - Öğrenci Ekle                    ║
║  4 - Öğrencileri Listele             ║
║  5 - Kitap Ödünç Ver                 ║
║  6 - Ödünç Listesini Görüntüle       ║
║  7 - Kitap Geri Teslim Al            ║
║  0 - Çıkış                           ║
╚══════════════════════════════════════╝
```

---

## 🧩 İşlevler

### 1️⃣ Kitap Ekle
- Kitap başlığı, yazar ve yayın yılı alınır
- Status otomatik olarak `AVAILABLE` olarak ayarlanır

### 2️⃣ Kitapları Listele
- Tüm kitaplar tablo formatında gösterilir
- Her kitabın durumu (AVAILABLE/BORROWED) görüntülenir

### 3️⃣ Öğrenci Ekle
- Öğrenci adı ve bölümü alınır
- Veritabanına kaydedilir

### 4️⃣ Öğrencileri Listele
- Tüm öğrenciler tablo formatında gösterilir

### 5️⃣ Kitap Ödünç Ver
- Öğrenci ID ve Kitap ID seçilir
- Ödünç tarihi girilir
- **Önemli:** Kitap zaten BORROWED ise işlem yapılmaz
- Kitap durumu `BORROWED` olarak güncellenir

### 6️⃣ Ödünç Listesini Görüntüle
- Tüm ödünç kayıtları listelenir
- Öğrenci adı, kitap adı, alış tarihi ve iade tarihi gösterilir
- İade edilmemiş kitaplar için iade tarihi "---" olarak görünür

### 7️⃣ Kitap Geri Teslim Al
- Ödünç ID seçilir
- İade tarihi girilir
- `returnDate` güncellenir
- Kitap durumu `AVAILABLE` olarak güncellenir

---

## 🚀 Kurulum ve Çalıştırma

### Gereksinimler
- Java 11 veya üzeri
- Maven 3.x

### Adımlar

1. **Projeyi indirin:**
```bash
git clone [repository-url]
cd SmartLibrary_2
```

2. **Bağımlılıkları yükleyin:**
```bash
mvn clean install
```

3. **Uygulamayı çalıştırın:**
```bash
mvn exec:java -Dexec.mainClass="app.App"
```

---

## ⚙️ Hibernate Konfigürasyonu

`hibernate.cfg.xml` dosyasında aşağıdaki ayarlar yapılmıştır:

```xml
<!-- SQLite Bağlantısı -->
<property name="hibernate.connection.driver_class">org.sqlite.JDBC</property>
<property name="hibernate.connection.url">jdbc:sqlite:smartlibrary.db</property>

<!-- Otomatik Tablo Oluşturma -->
<property name="hibernate.hbm2ddl.auto">update</property>
```

---

## 🚫 Kullanılmayan Teknolojiler

Bu projede aşağıdakiler **kullanılmamıştır**:
- ❌ JDBC ile SQL yazma
- ❌ Statement / PreparedStatement
- ❌ Spring / Spring Boot
- ❌ GUI (Swing / JavaFX)

---

## 📌 Notlar

- Veritabanı dosyası (`smartlibrary.db`) proje dizininde otomatik oluşturulur
- Tablolar Hibernate tarafından otomatik oluşturulur (`hbm2ddl.auto=update`)
- Tüm tarih girişleri `gg/aa/yyyy` formatındadır

---

## 📄 Lisans

Bu proje eğitim amaçlı geliştirilmiştir.

---

**© 2026 - İsmail Kerem Bayrakçı - Piri Reis Üniversitesi**
