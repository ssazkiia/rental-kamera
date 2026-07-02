package Eksepsi;

public class ContohEksepsi2 {
    public static void main(String[] args) {
        int pembilang = 2;
        int penyebut = 0;

        try {
            int hasil = pembilang / penyebut;
            System.out.println("Hasil = " + hasil);
        } catch (ArithmeticException e) {
            System.out.println("Kesalahan: pembagian dengan nol");
        }
    }
}
