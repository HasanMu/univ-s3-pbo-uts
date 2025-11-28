package UTS;

public class Main {
  public static void main(String[] args) {
    // ===== JALANKAN TEST CASE VALIDASI =====
    // Uncomment baris di bawah untuk menjalankan semua test validasi
    TestCase.runAllTests();
    
    // Atau jalankan test secara terpisah:
    // TestCase.testUserValidation();
    // TestCase.testMahasiswaValidation();
    // TestCase.testDosenValidation();
    // TestCase.testSetterMethods();
    
    // Test error cases dengan detail lengkap:
    TestCase.testErrorCases();
    
    Mahasiswa mhs1 = new Mahasiswa(
        "Hasan Muhammad",
        "hasan@utb-univ.ac.id",
        "Bandung",
        "0812345678",
        "M24552011092",
        "Teknik Informatika",
        4.00
      );

    MataKuliah matkul_1 = new MataKuliah("MK001", "Pemograman Berorientasi Objek 1", 3);

    Dosen dosen1 = new Dosen(
      "Siti Maryam", 
      "sitimaryam@utb-univ.ac.id", 
      "Bandung",
      "085846771744",
      "D1234567",
      matkul_1.getNamaMatkul()
    );

    
    System.out.println();
    System.out.println("===== Data Mahasiswa =====");
    mhs1.tampilkanInfo();
    mhs1.ambilMataKuliah(matkul_1);

    System.out.println();
    System.out.println("===== Data Dosen =====");
    dosen1.tampilkanInfo();
    dosen1.mengajar();
  }
}
