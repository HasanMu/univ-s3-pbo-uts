package UTS;

public class Mahasiswa extends User {
  private String nim;
  private String jurusan;
  private double ipk;

  public Mahasiswa(String nama, String email, String alamat, String noHP, String nim, String jurusan, double ipk) {
    super(nama, email, alamat, noHP);
    setNIM(nim);
    setJurusan(jurusan);
    setIpk(ipk);
  }

  public void setNIM(String nim) {
    Validation.make(nim, "NIM")
              .rules("required", "regex:^M\\d+$")
              .validateOrFail();

    this.nim = nim;
  }

  public void setJurusan(String jurusan) {
    Validation.make(jurusan, "Jurusan")
              .rules("required")
              .validateOrFail();

    this.jurusan = jurusan;
  }

  public void setIpk(double ipk) {
    Validation.make(ipk, "IPK")
              .rules("required", "between:0.0,4.0")
              .validateOrFail();

    this.ipk = ipk;
  }

  public void ambilMataKuliah(MataKuliah mk) {
    System.out.printf("Mahasiswa %s mengambil mata kuliah %s\n", super.getNama(), mk.getNamaMatkul());
  }

  @Override
  public void tampilkanInfo(){
    super.tampilkanInfo();
    System.out.printf("NIM\t: %s\n", this.nim);
    System.out.printf("Jurusan\t: %s\n", this.jurusan);
    System.out.printf("IPK\t: %.2f\n", this.ipk);
  }
}
