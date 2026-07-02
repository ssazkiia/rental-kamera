package pbo1_p6_tugasindividu;

public class MethodOverloading {
    int tambah(int a, int b) {
        return a + b;
    }

    int tambah(int a, int b, int c) {
        return a + b + c;
    }

    double tambah(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        MethodOverloading t = new MethodOverloading();
        System.out.println("Hasil tambah(2, 3): " + t.tambah(2, 3));
        System.out.println("Hasil tambah(2, 3, 4): " + t.tambah(2, 3, 4));
        System.out.println("Hasil tambah(2.5, 3.7): " + t.tambah(2.5, 3.7));
    }
}
