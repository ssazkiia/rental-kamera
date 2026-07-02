package inheritance1;

public class Sepeda {
    String warna;
    int tahunProduksi;
    int gir;

    // method (mutator)
    void setGir(int tambahanGir) {
        gir = gir + tambahanGir;
    }

    // method (accessor)
    int getGir() {
        return gir;
    }
}
