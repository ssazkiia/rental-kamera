import java.util.ArrayList;
import java.util.Scanner;

public class UangMasukKeluar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> uangMasuk = new ArrayList<>();
        ArrayList<Integer> uangKeluar = new ArrayList<>();

        System.out.println("=== INPUT UANG MASUK ===");
        while (true) {
            System.out.print("Masukkan jumlah uang masuk (0 untuk selesai): ");
            int masuk = scanner.nextInt();
            if (masuk == 0) break;
            uangMasuk.add(masuk);
        }

        System.out.println("\n=== INPUT UANG KELUAR ===");
        while (true) {
            System.out.print("Masukkan jumlah uang keluar (0 untuk selesai): ");
            int keluar = scanner.nextInt();
            if (keluar == 0) break;
            uangKeluar.add(keluar);
        }

        // Hitung total uang masuk dan keluar
        int totalMasuk = 0;
        for (int m : uangMasuk) {
            totalMasuk += m;
        }

        int totalKeluar = 0;
        for (int k : uangKeluar) {
            totalKeluar += k;
        }

        int saldo = totalMasuk - totalKeluar;

        // Tampilkan hasil
        System.out.println("\n=== RINCIAN TRANSAKSI ===");
        System.out.println("Uang Masuk: ");
        for (int i = 0; i < uangMasuk.size(); i++) {
            System.out.println("- Rp" + uangMasuk.get(i));
        }

        System.out.println("Total Uang Masuk: Rp" + totalMasuk);

        System.out.println("\nUang Keluar: ");
        for (int i = 0; i < uangKeluar.size(); i++) {
            System.out.println("- Rp" + uangKeluar.get(i));
        }

        System.out.println("Total Uang Keluar: Rp" + totalKeluar);

        System.out.println("\nSisa Saldo: Rp" + saldo);
        scanner.close();
    }
}