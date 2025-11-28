package UTS;

public class TestCase {
  
  // ANSI color codes untuk output
  private static final String RESET = "\u001B[0m";
  private static final String GREEN = "\u001B[32m";
  private static final String RED = "\u001B[31m";
  private static final String YELLOW = "\u001B[33m";
  private static final String BLUE = "\u001B[34m";

  /**
   * Test validasi setter untuk User
   */
  public static void testUserValidation() {
    System.out.println(BLUE + "\n========== TEST VALIDASI USER ==========" + RESET);
    
    // Test 1: Nama kosong
    testCase("Nama kosong", () -> {
      User user = new User("", "test@email.com", "Bandung", "081234567890");
    }, true);
    
    // Test 2: Nama valid
    testCase("Nama valid", () -> {
      User user = new User("John Doe", "test@email.com", "Bandung", "081234567890");
    }, false);
    
    // Test 3: Email tidak valid
    testCase("Email tidak valid", () -> {
      User user = new User("John Doe", "invalidemail", "Bandung", "081234567890");
    }, true);
    
    // Test 4: Email valid
    testCase("Email valid", () -> {
      User user = new User("John Doe", "john@example.com", "Bandung", "081234567890");
    }, false);
    
    // Test 5: Alamat kosong
    testCase("Alamat kosong", () -> {
      User user = new User("John Doe", "john@example.com", "", "081234567890");
    }, true);
    
    // Test 6: Alamat valid
    testCase("Alamat valid", () -> {
      User user = new User("John Doe", "john@example.com", "Jakarta", "081234567890");
    }, false);
    
    // Test 7: No HP kurang dari 10 digit
    testCase("No HP kurang dari 10 digit", () -> {
      User user = new User("John Doe", "john@example.com", "Jakarta", "08123");
    }, true);
    
    // Test 8: No HP valid (10 digit)
    testCase("No HP valid (10 digit)", () -> {
      User user = new User("John Doe", "john@example.com", "Jakarta", "0812345678");
    }, false);
  }

  /**
   * Test validasi setter untuk Mahasiswa
   */
  public static void testMahasiswaValidation() {
    System.out.println(BLUE + "\n========== TEST VALIDASI MAHASISWA ==========" + RESET);
    
    // Test 1: NIM kosong
    testCase("NIM kosong", () -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "", "Teknik Informatika", 3.5);
    }, true);
    
    // Test 2: NIM tidak sesuai format (tidak diawali M)
    testCase("NIM tidak diawali M", () -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "A123456789", "Teknik Informatika", 3.5);
    }, true);
    
    // Test 3: NIM tidak sesuai format (ada huruf di tengah)
    testCase("NIM format salah", () -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M123ABC456", "Teknik Informatika", 3.5);
    }, true);
    
    // Test 4: NIM valid
    testCase("NIM valid", () -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "Teknik Informatika", 3.5);
    }, false);
    
    // Test 5: Jurusan kosong
    testCase("Jurusan kosong", () -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "", 3.5);
    }, true);
    
    // Test 6: Jurusan valid
    testCase("Jurusan valid", () -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "Sistem Informasi", 3.5);
    }, false);
    
    // Test 7: IPK kurang dari 0.0
    testCase("IPK kurang dari 0.0", () -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "Teknik Informatika", -0.5);
    }, true);
    
    // Test 8: IPK lebih dari 4.0
    testCase("IPK lebih dari 4.0", () -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "Teknik Informatika", 4.5);
    }, true);
    
    // Test 9: IPK valid (0.0)
    testCase("IPK valid (0.0)", () -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "Teknik Informatika", 0.0);
    }, false);
    
    // Test 10: IPK valid (4.0)
    testCase("IPK valid (4.0)", () -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "Teknik Informatika", 4.0);
    }, false);
    
    // Test 11: IPK valid (3.75)
    testCase("IPK valid (3.75)", () -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "Teknik Informatika", 3.75);
    }, false);
  }

  /**
   * Test validasi setter untuk Dosen
   */
  public static void testDosenValidation() {
    System.out.println(BLUE + "\n========== TEST VALIDASI DOSEN ==========" + RESET);
    
    // Test 1: NIDN kosong
    testCase("NIDN kosong", () -> {
      Dosen dosen = new Dosen("Dr. Smith", "smith@email.com", "Jakarta", "0812345678", 
                               "", "Pemrograman");
    }, true);
    
    // Test 2: NIDN tidak diawali D
    testCase("NIDN tidak diawali D", () -> {
      Dosen dosen = new Dosen("Dr. Smith", "smith@email.com", "Jakarta", "0812345678", 
                               "N123456", "Pemrograman");
    }, true);
    
    // Test 3: NIDN format salah
    testCase("NIDN format salah", () -> {
      Dosen dosen = new Dosen("Dr. Smith", "smith@email.com", "Jakarta", "0812345678", 
                               "D123ABC", "Pemrograman");
    }, true);
    
    // Test 4: NIDN valid
    testCase("NIDN valid", () -> {
      Dosen dosen = new Dosen("Dr. Smith", "smith@email.com", "Jakarta", "0812345678", 
                               "D1234567", "Pemrograman");
    }, false);
    
    // Test 5: Mata Kuliah Ajar kosong
    testCase("Mata Kuliah Ajar kosong", () -> {
      Dosen dosen = new Dosen("Dr. Smith", "smith@email.com", "Jakarta", "0812345678", 
                               "D1234567", "");
    }, true);
    
    // Test 6: Mata Kuliah Ajar valid
    testCase("Mata Kuliah Ajar valid", () -> {
      Dosen dosen = new Dosen("Dr. Smith", "smith@email.com", "Jakarta", "0812345678", 
                               "D1234567", "Basis Data");
    }, false);
  }

  /**
   * Test validasi setter menggunakan metode set langsung
   */
  public static void testSetterMethods() {
    System.out.println(BLUE + "\n========== TEST SETTER METHODS ==========" + RESET);
    
    // Test setter Mahasiswa
    testCase("Setter NIM - invalid format", () -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "TI", 3.5);
      mhs.setNIM("123456");
    }, true);
    
    testCase("Setter NIM - valid", () -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "TI", 3.5);
      mhs.setNIM("M99999999999");
    }, false);
    
    testCase("Setter Jurusan - kosong", () -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "TI", 3.5);
      mhs.setJurusan("");
    }, true);
    
    testCase("Setter IPK - di luar range", () -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "TI", 3.5);
      mhs.setIpk(5.0);
    }, true);
    
    // Test setter User
    testCase("Setter Email - invalid", () -> {
      User user = new User("John", "john@email.com", "Jakarta", "0812345678");
      user.setEmail("notanemail");
    }, true);
    
    testCase("Setter NoHP - terlalu pendek", () -> {
      User user = new User("John", "john@email.com", "Jakarta", "0812345678");
      user.setNoHP("081");
    }, true);
    
    // Test setter Dosen
    testCase("Setter NIDN - invalid", () -> {
      Dosen dosen = new Dosen("Dr. Smith", "smith@email.com", "Jakarta", "0812345678", 
                               "D1234567", "Pemrograman");
      dosen.setNIDN("X123456");
    }, true);
  }

  /**
   * Test case yang menampilkan error detail
   */
  public static void testErrorCases() {
    System.out.println(BLUE + "\n========== TEST ERROR CASES (DENGAN DETAIL) ==========" + RESET);
    
    // Test 1: Error Nama kosong
    System.out.println("\n" + YELLOW + "Test 1: Nama kosong" + RESET);
    testCaseWithErrorDetail(() -> {
      User user = new User("", "test@email.com", "Bandung", "081234567890");
    });
    
    // Test 2: Error Email tidak valid
    System.out.println("\n" + YELLOW + "Test 2: Email tidak valid" + RESET);
    testCaseWithErrorDetail(() -> {
      User user = new User("John Doe", "invalidemail", "Bandung", "081234567890");
    });
    
    // Test 3: Error Alamat kosong
    System.out.println("\n" + YELLOW + "Test 3: Alamat kosong" + RESET);
    testCaseWithErrorDetail(() -> {
      User user = new User("John Doe", "john@example.com", "", "081234567890");
    });
    
    // Test 4: Error No HP kurang dari 10 digit
    System.out.println("\n" + YELLOW + "Test 4: No HP kurang dari 10 digit" + RESET);
    testCaseWithErrorDetail(() -> {
      User user = new User("John Doe", "john@example.com", "Jakarta", "08123");
    });
    
    // Test 5: Error NIM tidak sesuai format
    System.out.println("\n" + YELLOW + "Test 5: NIM tidak diawali M" + RESET);
    testCaseWithErrorDetail(() -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "A123456789", "Teknik Informatika", 3.5);
    });
    
    // Test 6: Error NIM format salah (ada huruf)
    System.out.println("\n" + YELLOW + "Test 6: NIM format salah" + RESET);
    testCaseWithErrorDetail(() -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M123ABC456", "Teknik Informatika", 3.5);
    });
    
    // Test 7: Error Jurusan kosong
    System.out.println("\n" + YELLOW + "Test 7: Jurusan kosong" + RESET);
    testCaseWithErrorDetail(() -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "", 3.5);
    });
    
    // Test 8: Error IPK kurang dari 0.0
    System.out.println("\n" + YELLOW + "Test 8: IPK kurang dari 0.0" + RESET);
    testCaseWithErrorDetail(() -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "Teknik Informatika", -0.5);
    });
    
    // Test 9: Error IPK lebih dari 4.0
    System.out.println("\n" + YELLOW + "Test 9: IPK lebih dari 4.0" + RESET);
    testCaseWithErrorDetail(() -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "Teknik Informatika", 4.5);
    });
    
    // Test 10: Error NIDN tidak diawali D
    System.out.println("\n" + YELLOW + "Test 10: NIDN tidak diawali D" + RESET);
    testCaseWithErrorDetail(() -> {
      Dosen dosen = new Dosen("Dr. Smith", "smith@email.com", "Jakarta", "0812345678", 
                               "N123456", "Pemrograman");
    });
    
    // Test 11: Error NIDN format salah
    System.out.println("\n" + YELLOW + "Test 11: NIDN format salah" + RESET);
    testCaseWithErrorDetail(() -> {
      Dosen dosen = new Dosen("Dr. Smith", "smith@email.com", "Jakarta", "0812345678", 
                               "D123ABC", "Pemrograman");
    });
    
    // Test 12: Error Mata Kuliah Ajar kosong
    System.out.println("\n" + YELLOW + "Test 12: Mata Kuliah Ajar kosong" + RESET);
    testCaseWithErrorDetail(() -> {
      Dosen dosen = new Dosen("Dr. Smith", "smith@email.com", "Jakarta", "0812345678", 
                               "D1234567", "");
    });
    
    // Test 13: Error setter NIM setelah object dibuat
    System.out.println("\n" + YELLOW + "Test 13: Setter NIM dengan format invalid" + RESET);
    testCaseWithErrorDetail(() -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "TI", 3.5);
      mhs.setNIM("123456");
    });
    
    // Test 14: Error setter Email invalid
    System.out.println("\n" + YELLOW + "Test 14: Setter Email dengan format invalid" + RESET);
    testCaseWithErrorDetail(() -> {
      User user = new User("John", "john@email.com", "Jakarta", "0812345678");
      user.setEmail("notanemail");
    });
    
    // Test 15: Error setter IPK di luar range
    System.out.println("\n" + YELLOW + "Test 15: Setter IPK di luar range" + RESET);
    testCaseWithErrorDetail(() -> {
      Mahasiswa mhs = new Mahasiswa("John", "john@email.com", "Bandung", "0812345678", 
                                     "M24552011092", "TI", 3.5);
      mhs.setIpk(5.0);
    });
  }

  /**
   * Jalankan semua test
   */
  public static void runAllTests() {
    System.out.println(YELLOW + "\n" + RESET);
    System.out.println(YELLOW + "MENJALANKAN SEMUA TEST VALIDASI" + RESET);
    System.out.println(YELLOW + "---------------------------------" + RESET);
    
    testUserValidation();
    testMahasiswaValidation();
    testDosenValidation();
    testSetterMethods();
    
    System.out.println(YELLOW + "\n" + RESET);
    System.out.println(YELLOW + "TEST SELESAI DILAKSANAKAN" + RESET);
    System.out.println(YELLOW + "---------------------------------" + RESET);
  }

  /**
   * Helper method untuk menjalankan test case
   */
  private static void testCase(String testName, TestRunnable test, boolean shouldFail) {
    try {
      test.run();
      if (shouldFail) {
        System.out.println(RED + "✗ FAIL: " + testName + " - Expected exception but none thrown" + RESET);
      } else {
        System.out.println(GREEN + "✓ PASS: " + testName + RESET);
      }
    } catch (Exception e) {
      if (shouldFail) {
        System.out.println(GREEN + "✓ PASS: " + testName + " - " + e.getMessage() + RESET);
      } else {
        System.out.println(RED + "✗ FAIL: " + testName + " - Unexpected exception: " + e.getMessage() + RESET);
      }
    }
  }

  /**
   * Helper method untuk menjalankan test case dengan menampilkan detail error
   */
  private static void testCaseWithErrorDetail(TestRunnable test) {
    try {
      test.run();
      System.out.println(RED + "Status: TIDAK ADA ERROR (Seharusnya error!)" + RESET);
    } catch (IllegalArgumentException e) {
      System.out.println(GREEN + "Status: ERROR TERDETEKSI ✓" + RESET);
      System.out.println(RED + "Error Type: IllegalArgumentException" + RESET);
      System.out.println(RED + "Error Message: " + e.getMessage() + RESET);
      System.out.println("Stack Trace:");
      StackTraceElement[] stackTrace = e.getStackTrace();
      for (int i = 0; i < Math.min(3, stackTrace.length); i++) {
        System.out.println("  at " + stackTrace[i]);
      }
    } catch (Exception e) {
      System.out.println(GREEN + "Status: ERROR TERDETEKSI ✓" + RESET);
      System.out.println(RED + "Error Type: " + e.getClass().getSimpleName() + RESET);
      System.out.println(RED + "Error Message: " + e.getMessage() + RESET);
      System.out.println("Stack Trace:");
      StackTraceElement[] stackTrace = e.getStackTrace();
      for (int i = 0; i < Math.min(3, stackTrace.length); i++) {
        System.out.println("  at " + stackTrace[i]);
      }
    }
  }

  /**
   * Functional interface untuk test case
   */
  @FunctionalInterface
  private interface TestRunnable {
    void run() throws Exception;
  }
}
