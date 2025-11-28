package UTS;

public class User {
  private String nama;
  private String email;
  private String alamat;
  private String noHP;

  public User(String nama, String email, String alamat, String noHP) {
    setNama(nama);
    setEmail(email);
    setAlamat(alamat);
    setNoHP(noHP);
  }

  public void setNama(String nama) {
    Validation.make(nama, "Nama")
              .rules("required")
              .validateOrFail();

    this.nama = nama;
  }

  public void setEmail(String email) {
    Validation.make(email, "Email")
              .rules("required", "email")
              .validateOrFail();

    this.email = email;
  }

  public void setAlamat(String alamat) {
    Validation.make(alamat, "Alamat")
              .rules("required")
              .validateOrFail();

    this.alamat = alamat;
  }

  public void setNoHP(String noHp) {
    Validation.make(noHp, "No HP")
              .rules("min_digits:10")
              .validateOrFail();
              
    this.noHP = noHp;
  }

  public String getNama() {
    return this.nama;
  }

  public String getEmail() {
    return this.email;
  }

  public String getAlamat() {
    return this.alamat;
  }

  public String getNoHP() {
    return this.noHP;
  }

  public void tampilkanInfo() {
    System.out.printf("Nama\t: %s\n", this.nama);
    System.out.printf("Email\t: %s\n", this.email);
    System.out.printf("Alamat\t: %s\n", this.alamat);
    System.out.printf("No HP\t: %s\n", this.noHP);
  }
}
