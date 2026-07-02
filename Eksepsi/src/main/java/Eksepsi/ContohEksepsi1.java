package Eksepsi;

public class ContohEksepsi1 {
    public static void main(String[] args) {
        int[] A = new int[5];
        try {
            A[5] = 100;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Kesalahan: indeks array di luar batas");
        }
    }
}
