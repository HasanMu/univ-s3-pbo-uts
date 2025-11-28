# UTS - Pemrograman Berorientasi Objek

Proyek UTS Pemrograman Berorientasi Objek yang mengimplementasikan sistem manajemen data Mahasiswa, Dosen, dan Mata Kuliah dengan konsep OOP (Inheritance, Encapsulation, Validation).

## 📋 Deskripsi Proyek

Aplikasi ini mendemonstrasikan konsep-konsep OOP dalam Java:

- **Inheritance (Pewarisan)**: Class `Mahasiswa` dan `Dosen` mewarisi dari class `User`
- **Encapsulation**: Penggunaan private attributes dengan getter/setter
- **Validation**: Validasi input menggunakan custom validation class
- **Exception Handling**: Penanganan error dengan `IllegalArgumentException`

## 🗂️ Struktur Class

```
User (Parent Class)
├── Mahasiswa (Child Class)
└── Dosen (Child Class)

MataKuliah (Independent Class)
Validation (Utility Class)
TestCase (Test Utility Class)
```

### Class Details:

1. **User.java** - Base class dengan attributes:
   - nama (String)
   - email (String)
   - alamat (String)
   - noHP (String)

2. **Mahasiswa.java** - Extends User, tambahan:
   - nim (String) - Format: M diikuti angka
   - jurusan (String)
   - ipk (double) - Range: 0.0 - 4.0

3. **Dosen.java** - Extends User, tambahan:
   - nidn (String) - Format: D diikuti angka
   - mataKuliahAjar (String)

4. **MataKuliah.java** - Class untuk mata kuliah:
   - kodeMatkul (String)
   - namaMatkul (String)
   - sks (int)

5. **Validation.java** - Custom validation utility
6. **TestCase.java** - Unit testing untuk validasi

## 🚀 Cara Menjalankan Program

### Prasyarat

Pastikan sudah terinstal:
- **Java Development Kit (JDK)** versi 8 atau lebih tinggi
- **Git** untuk cloning repository

### Langkah 1: Clone Repository

```bash
git clone https://github.com/HasanMu/univ-s3-pbo-uts.git
cd univ-s3-pbo-uts
```

### Langkah 2: Navigasi ke Folder UTS

```bash
# Untuk Windows (PowerShell/CMD)
cd "UTS"

# Untuk Linux/Mac
cd UTS
```

### Langkah 3: Compile Program

Kembali ke root directory project, kemudian compile:

```bash
# Kembali ke root folder
cd ..

# Compile semua file Java di package UTS
javac UTS/*.java
```

### Langkah 4: Jalankan Program

```bash
# Jalankan program utama
java UTS.Main
```

atau jika menggunakan file path:

```bash
java UTS/Main.java
```

## 🧪 Menjalankan Test Case

Program ini dilengkapi dengan Test Case untuk validasi. Edit file `Main.java` untuk mengaktifkan test:

### Opsi 1: Jalankan Semua Test

Uncomment baris ini di `Main.java`:

```java
TestCase.runAllTests();
```

### Opsi 2: Jalankan Test Spesifik

```java
// Test validasi User (nama, email, alamat, noHP)
TestCase.testUserValidation();

// Test validasi Mahasiswa (NIM, jurusan, IPK)
TestCase.testMahasiswaValidation();

// Test validasi Dosen (NIDN, mata kuliah ajar)
TestCase.testDosenValidation();

// Test setter methods
TestCase.testSetterMethods();

// Test error cases dengan detail lengkap
TestCase.testErrorCases();
```

## 📝 Contoh Output Program

### Output Normal:

```
===== Data Mahasiswa =====
Nama    : Hasan Muhammad
Email   : hasan@utb-univ.ac.id
Alamat  : Bandung
No HP   : 0812345678
NIM     : M24552011092
Jurusan : Teknik Informatika
IPK     : 4.00
Mahasiswa Hasan Muhammad mengambil mata kuliah Pemograman Berorientasi Objek 1

===== Data Dosen =====
Nama    : Siti Maryam
Email   : sitimaryam@utb-univ.ac.id
Alamat  : Bandung
No HP   : 085846771744
NIDN    : D1234567
Mata Kuliah Ajar: Pemograman Berorientasi Objek 1
Dosen Siti Maryam sedang mengajar mata kuliah Pemograman Berorientasi Objek 1
```

### Output Test Case:

```
========== TEST VALIDASI USER ==========
✓ PASS: Nama kosong - Nama is required
✓ PASS: Nama valid
✓ PASS: Email tidak valid - Email must be a valid email address
✓ PASS: Email valid
...
```

## ⚙️ Aturan Validasi

### User:
- ✅ Nama: Tidak boleh kosong
- ✅ Email: Format email valid (@domain.com)
- ✅ Alamat: Tidak boleh kosong
- ✅ No HP: Minimal 10 digit

### Mahasiswa:
- ✅ NIM: Format M diikuti angka (contoh: M24552011092)
- ✅ Jurusan: Tidak boleh kosong
- ✅ IPK: Antara 0.0 sampai 4.0

### Dosen:
- ✅ NIDN: Format D diikuti angka (contoh: D1234567)
- ✅ Mata Kuliah Ajar: Tidak boleh kosong

## 🛠️ Troubleshooting

### Error: "package UTS does not exist"

**Solusi**: Pastikan Anda menjalankan compile dan run dari **root directory** project, bukan dari dalam folder UTS.

```bash
# Pastikan di root project
cd "c:\Users\cifo\Projects\Java\Semester 3\PBO"

# Kemudian compile dan run
javac UTS/*.java
java UTS.Main
```

### Error: "class not found"

**Solusi**: Pastikan semua file .class sudah di-compile dengan benar.

```bash
# Hapus file .class lama (opsional)
del UTS\*.class   # Windows
rm UTS/*.class    # Linux/Mac

# Compile ulang
javac UTS/*.java
```

### Error validasi saat input data

Ini adalah **behavior yang diharapkan**. Program akan throw `IllegalArgumentException` jika data tidak sesuai aturan validasi. Pastikan input sesuai dengan aturan validasi di atas.

## 📚 Cara Modifikasi Data

Edit file `Main.java` untuk mengubah data mahasiswa atau dosen:

```java
Mahasiswa mhs1 = new Mahasiswa(
    "Nama Lengkap",           // Nama
    "email@domain.com",       // Email (harus format valid)
    "Alamat Lengkap",         // Alamat
    "08123456789",            // No HP (min 10 digit)
    "M12345678901",           // NIM (awali dengan M)
    "Nama Jurusan",           // Jurusan
    3.75                      // IPK (0.0 - 4.0)
);
```

## 🎯 Fitur Tambahan

### Custom Validation

Class `Validation.java` menyediakan validation builder pattern:

```java
Validation.make(value, "Field Name")
    .rules("required", "email", "min_digits:10")
    .validateOrFail();
```

### Testing Framework

Test case dilengkapi dengan:
- ✓ Color-coded output (hijau = pass, merah = fail)
- ✓ Detail error message
- ✓ Stack trace untuk debugging
- ✓ 40+ test scenarios

## 👨‍💻 Developer

- **Nama**: Hasan Muhammad
- **Repository**: [univ-s3-pbo-uts](https://github.com/HasanMu/univ-s3-pbo-uts)

## 📄 Lisensi

Project ini dibuat untuk keperluan akademik UTS Pemrograman Berorientasi Objek.
