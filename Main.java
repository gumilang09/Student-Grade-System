import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<GradeBook> listLaporan = new ArrayList<>();

        System.out.println("=== PROGRAM INPUT NILAI MAHASISWA ===");

        String lanjutMhs = "y";
        while (lanjutMhs.equalsIgnoreCase("y")) {
            try {
                System.out.print("Masukkan NIM    : ");
                String nim = sc.nextLine();
                System.out.print("Masukkan Nama   : ");
                String nama = sc.nextLine();
                System.out.print("Masukkan Kelas  : ");
                String kelas = sc.nextLine();

                Student s = new Student(nim, nama, kelas);
                GradeBook gb = new GradeBook(s);

                String lanjutNilai = "y";
                while (lanjutNilai.equalsIgnoreCase("y")) {
                    try {
                        System.out.print("Mata Kuliah     : ");
                        String mk = sc.nextLine();
                        System.out.print("Nilai (0-100)   : ");
                        double n = Double.parseDouble(sc.nextLine());
                        gb.tambahNilai(mk, n);
                    } catch (NumberFormatException e) {
                        System.out.println("[ERROR] Input nilai harus berupa angka.");
                        continue;
                    } catch (IllegalArgumentException e) {
                        System.out.println("[ERROR] " + e.getMessage() + " Silakan ulangi.");
                        continue;
                    }

                    System.out.print("Tambah nilai lagi? (y/n): ");
                    lanjutNilai = sc.nextLine();
                }

                listLaporan.add(gb);

            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage() + " Data mahasiswa tidak disimpan.");
                System.out.print("Tambah mahasiswa lain? (y/n): ");
                lanjutMhs = sc.nextLine();
                continue;
            }

            System.out.print("Tambah mahasiswa lain? (y/n): ");
            lanjutMhs = sc.nextLine();
        }

        System.out.println("\n\n========== HASIL RAPORT ==========");
        for (GradeBook g : listLaporan) {
            g.tampilkanRaport();
            System.out.println();
        }
    }
}