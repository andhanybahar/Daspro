import java.util.Scanner;

public class Percobaan3 {

    static double hitungLaba(double saldo, int tahun, double persentaseLaba) {
        if (tahun == 0) {
            return (saldo);
        } else {
            double faktor = 1 + (persentaseLaba / 100.0);
            return (faktor * hitungLaba(saldo, tahun - 1, persentaseLaba));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal, persentaseLaba;
        int tahun;

        System.out.print("Jumlah saldo awal : ");
        saldoAwal = sc.nextDouble();
        System.out.print("Persentase laba (%) : ");
        persentaseLaba = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun) : ");
        tahun = sc.nextInt();

        System.out.println("Jumlah saldo setelah " + tahun + " tahun : "
                + hitungLaba(saldoAwal, tahun, persentaseLaba));
        sc.close();
    }
}