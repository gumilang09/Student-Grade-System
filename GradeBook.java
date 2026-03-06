import java.util.ArrayList;

public class GradeBook {
    private Student mhs;
    private ArrayList<GradeRecord> daftarNilai;

    // Constructor utama
    public GradeBook(Student mhs) {
        if (mhs == null) {
            throw new IllegalArgumentException("Student tidak boleh null.");
        }
        this.mhs = mhs;
        this.daftarNilai = new ArrayList<>();
    }

    // Constructor kedua: langsung isi nilai awal sekaligus
    public GradeBook(Student mhs, ArrayList<GradeRecord> daftarNilai) {
        if (mhs == null) {
            throw new IllegalArgumentException("Student tidak boleh null.");
        }
        if (daftarNilai == null) {
            throw new IllegalArgumentException("Daftar nilai tidak boleh null.");
        }
        this.mhs = mhs;
        this.daftarNilai = new ArrayList<>(daftarNilai);
    }

    // Getter
    public Student getMhs() { return mhs; }
    public ArrayList<GradeRecord> getDaftarNilai() { return new ArrayList<>(daftarNilai); }

    // Setter dengan validasi
    public void setMhs(Student mhs) {
        if (mhs == null) {
            throw new IllegalArgumentException("Student tidak boleh null.");
        }
        this.mhs = mhs;
    }

    // Method tambah nilai dengan validasi
    public void tambahNilai(String matkul, double nilai) {
        GradeRecord recordBaru = new GradeRecord(matkul, nilai); // validasi ada di constructor
        daftarNilai.add(recordBaru);
    }

    // Method hitung rata-rata
    public double hitungRataRata() {
        if (daftarNilai.isEmpty()) return 0.0;
        double total = 0;
        for (GradeRecord gr : daftarNilai) {
            total += gr.getNilai();
        }
        return total / daftarNilai.size();
    }

    // Method tampilkan raport
    public void tampilkanRaport() {
        if (mhs == null) {
            System.out.println("[ERROR] Data mahasiswa tidak ditemukan.");
            return;
        }
        System.out.println("==============================");
        System.out.println("Nama  : " + mhs.getNama());
        System.out.println("NIM   : " + mhs.getNim());
        System.out.println("Kelas : " + mhs.getKelas());
        System.out.println("------------------------------");

        if (daftarNilai.isEmpty()) {
            System.out.println("Belum ada nilai yang diinputkan.");
        } else {
            for (GradeRecord gr : daftarNilai) {
                System.out.println(gr.toString());
            }
            System.out.println("------------------------------");
            System.out.println("Rata-rata: " + String.format("%.2f", hitungRataRata()));
        }
        System.out.println("==============================");
    }
}