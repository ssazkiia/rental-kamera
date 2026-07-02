package pbo1_p6_tugasindividu;

public class OverloadingDasar {
    void tampilPesan() {
        System.out.println("Ini adalah method tanpa parameter.");
    }

    void tampilPesan(String nama) {
        System.out.println("Halo, " + nama + "!");
    }

    public static void main(String[] args) {
        OverloadingDasar obj = new OverloadingDasar();
        obj.tampilPesan();
        obj.tampilPesan("Reena");
    }
}
