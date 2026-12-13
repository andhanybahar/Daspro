import java.util.Locale;
import java.util.Scanner;

public class Tugas2 {

    static String formatRupiah(double nilai) {
        return "Rp" + String.format(Locale.US, "%.2f", nilai).replace('.', ',');
    }

    static double hitungHargaDiskon(double hargaAwal, int tahap) {
        if (tahap <= 0) {
            return hargaAwal;
        }
        double hargaSebelumnya = hitungHargaDiskon(hargaAwal, tahap - 1);
        double hargaSetelahDiskon = hargaSebelumnya * 0.90;
        System.out.println("Harga setelah diskon tahap " + tahap + ": " + formatRupiah(hargaSetelahDiskon));
        return hargaSetelahDiskon;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int jumlahTahap = sc.nextInt();

        System.out.println();
        double hargaAkhir = hitungHargaDiskon(hargaAwal, jumlahTahap);
        System.out.println("\nHarga akhir: " + formatRupiah(hargaAkhir));

        sc.close();
    }
}