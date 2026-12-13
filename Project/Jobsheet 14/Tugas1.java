import java.util.Scanner;

public class Tugas1 {

    static int jumlahGenapRekursif(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n == 1) {
            System.out.print(2);
            return 2;
        } else {
            int hasilSebelumnya = jumlahGenapRekursif(n - 1);
            int suku = 2 * n;
            System.out.print(" + " + suku);
            return hasilSebelumnya + suku;
        }
    }

    static int jumlahGenapIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int suku = 2 * i;
            if (i == 1) {
                System.out.print(suku);
            } else {
                System.out.print(" + " + suku);
            }
            total += suku;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        System.out.println("\nRekursif:");
        int totalRekursif = jumlahGenapRekursif(n);
        System.out.println(" = " + totalRekursif);

        System.out.println("\nIteratif:");
        int totalIteratif = jumlahGenapIteratif(n);
        System.out.println(" = " + totalIteratif);

        sc.close();
    }
}