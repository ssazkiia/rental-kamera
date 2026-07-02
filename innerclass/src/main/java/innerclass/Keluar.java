package innerclass;

public class Keluar {

    // Inner Class Mobil
    private class Mobil {
        private String merk = "Daihatsu";
        private float kecepatan = 360.0f;

        private void jalankan() {
            System.out.println("Merk Mobil: " + merk);
            System.out.println("Kecepatan Mobil: " + kecepatan);
        }
    }

    // Inner Class Pengguna
    private class Pengguna {
        private String nama = "Adi";
        private int umur = 45;

        private void identitas() {
            System.out.println("Nama Saya: " + nama);
            System.out.println("Usia Saya: " + umur);
        }
    }

    public static void main(String[] args) {

        Keluar outerClass = new Keluar();

        Keluar.Mobil data1 = outerClass.new Mobil();
        Keluar.Pengguna data2 = outerClass.new Pengguna();

        System.out.println("===== DATA DARI CLASS MOBIL =====");
        data1.jalankan();

        System.out.println("\n===== DATA DARI CLASS PENGGUNA =====");
        data2.identitas();
    }
}
