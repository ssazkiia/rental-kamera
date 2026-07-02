package inheritance1;

public class SepedaGunungBeraksi {
    public static void main(String[] args) {

        SepedaGunung sepeda = new SepedaGunung();

        sepeda.warna = "Hitam";
        sepeda.tahunProduksi = 2006;
        sepeda.gir = 2;
        sepeda.setGir(2);

        System.out.println("Kring-kring Sepedaku..");
        System.out.println("Warna                : " + sepeda.warna);
        System.out.println("Tahun Produksi       : " + sepeda.tahunProduksi);
        System.out.println("Gir Sekarang         : " + sepeda.getGir());
    }
}
