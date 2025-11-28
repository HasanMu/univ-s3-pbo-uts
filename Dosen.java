package UTS;

public class Dosen extends User {
  private String nidn;
  private String mataKuliahAjar;

  public Dosen(String nama, String email, String alamat, String noHP, String nidn, String mataKuliahAjar) {
    super(nama, email, alamat, noHP);
    setNIDN(nidn);
    setMataKuliahAjar(mataKuliahAjar);
  }

  public void setNIDN(String nidn) {
    Validation.make(nidn, "NIDN")
              .rules("required", "regex:^D\\d+$")
              .validateOrFail();

    this.nidn = nidn;
  }

  public void setMataKuliahAjar(String mataKuliahAjar) {
    Validation.make(mataKuliahAjar, "Mata Kuliah Ajar")
              .rules("required")
              .validateOrFail();

    this.mataKuliahAjar = mataKuliahAjar;
  }

  public String getNIDN() {
    return this.nidn;
  }

  public String getMataKuliahAjar() {
    return this.mataKuliahAjar;
  }

  @Override
  public void tampilkanInfo(){
    super.tampilkanInfo();
    System.out.printf("NIDN\t: %s\n", this.nidn);
    System.out.printf("Mata Kuliah Ajar\t: %s\n", this.mataKuliahAjar);
  }

  public void mengajar() {
    System.out.printf("Dosen %s sedang mengajar mata kuliah %s\n", super.getNama(), this.mataKuliahAjar);
  }
  
}
