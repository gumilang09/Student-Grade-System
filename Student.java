public class Student {
    private String nim;
    private String nama;
    private String kelas;

    public Student(String nim, String nama, String kelas) {
        setNim(nim);
        setNama(nama);
        setKelas(kelas);
    }

    public Student() {
        this.nim = "";
        this.nama = "";
        this.kelas = "";
    }

    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public String getKelas() { return kelas; }

    public void setNim(String nim) {
        if (nim == null || nim.trim().isEmpty()) {
            throw new IllegalArgumentException("NIM tidak boleh kosong.");
        }
        this.nim = nim.trim();
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong.");
        }
        this.nama = nama.trim();
    }

    public void setKelas(String kelas) {
        if (kelas == null || kelas.trim().isEmpty()) {
            throw new IllegalArgumentException("Kelas tidak boleh kosong.");
        }
        this.kelas = kelas.trim();
    }

    @Override
    public String toString() {
        return "Student{NIM='" + nim + "', Nama='" + nama + "', Kelas='" + kelas + "'}";
    }
}