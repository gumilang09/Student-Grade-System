public class GradeRecord {
    private String matkul;
    private double nilai;

    public GradeRecord(String matkul, double nilai) {
        setMatkul(matkul);
        setNilai(nilai);
    }

    public String getMatkul() { return matkul; }
    public double getNilai() { return nilai; }

    public void setMatkul(String matkul) {
        if (matkul == null || matkul.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama mata kuliah tidak boleh kosong.");
        }
        this.matkul = matkul.trim();
    }

    public void setNilai(double nilai) {
        if (nilai < 0 || nilai > 100) {
            throw new IllegalArgumentException("Nilai harus antara 0 dan 100.");
        }
        this.nilai = nilai;
    }

    public String getHuruf() {
        if (nilai >= 85) return "A";
        else if (nilai >= 70) return "B";
        else if (nilai >= 55) return "C";
        else if (nilai >= 40) return "D";
        else return "E";
    }

    @Override
    public String toString() {
        return matkul + " : " + nilai + " (" + getHuruf() + ")";
    }
}