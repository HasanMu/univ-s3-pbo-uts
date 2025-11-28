package UTS;

public class MataKuliah {
  private String kode;
  private String namaMatkul; 
  private int sks; 

  public MataKuliah(String kode, String namaMatkul, int sks) {
    setKode(kode);
    setNamaMatkul(namaMatkul);
    setSKS(sks);
  }

  public void setKode(String kode) {
    Validation.make(kode, "Kode Matakuliah")
              .rules("regex:^MK\\d+$")
              .validateOrFail();

    this.kode = kode;
  }

  public void setNamaMatkul(String namaMatkul) {
    Validation.make(namaMatkul, "Nama Matakuliah")
              .rules("required")
              .validateOrFail();
              
    this.namaMatkul = namaMatkul;
  }

  public void setSKS(int sks) {
    Validation.make(sks, "SKS Matakuliah")
              .rules("required", "between:1,4")
              .validateOrFail();
              
    this.sks = sks;
  }

  public String getKodeMatkul() {
    return this.kode;
  }

  public String getNamaMatkul() {
    return this.namaMatkul;
  }

  public int getSksMatkul() {
    return this.sks;
  }
}
