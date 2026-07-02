import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilih;

        System.out.println("=====================================");
        System.out.println("Selamat datang di STM Tadika Mesra");
        System.out.println("=====================================");

        double saldoAwal = DataDummy.getSaldo(); // Simpan saldo awal

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Tampilkan semua transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = input.nextInt();

            switch (pilih) {
                case 1:
                    System.out.println("\n=== DAFTAR TRANSAKSI ===");
                    TransaksiService.tampilkanSemuaTransaksi();
                    
                    double totalPemasukan = DataDummy.getTotalPemasukan();
                    double totalPengeluaran = DataDummy.getTotalPengeluaran();
                    double saldoAkhir = DataDummy.getSaldo();

                    System.out.println("-------------------------------------");
                    System.out.println("Saldo Awal        : Rp" + formatRupiah(saldoAwal));
                    System.out.println("Total Pemasukan   : Rp" + formatRupiah(totalPemasukan));
                    System.out.println("Total Pengeluaran : Rp" + formatRupiah(totalPengeluaran));
                    System.out.println("Saldo Akhir       : Rp" + formatRupiah(saldoAkhir));
                    System.out.println("-------------------------------------");
                    break;

                case 0:
                    System.out.println("Terima kasih! Program selesai.");
                    break;

                default:
                    System.out.println("[!] Menu tidak dikenali.");
            }

        } while (pilih != 0);

        input.close();
    }

    public static String formatRupiah(double nominal) {
        NumberFormat nf = NumberFormat.getNumberInstance(new Locale("in", "ID"));
        return nf.format(nominal);
    }
}