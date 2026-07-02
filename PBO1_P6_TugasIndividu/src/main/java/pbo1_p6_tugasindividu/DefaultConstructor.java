package pbo1_p6_tugasindividu;

public class DefaultConstructor {
    String nama;
    int umur;

    // Default Constructor
    public DefaultConstructor() {
        nama = "Tanpa Nama";
        umur = 0;
        System.out.println("Constructor dijalankan!");
    }

    public void info() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
    }

    public static void main(String[] args) {
        DefaultConstructor user = new DefaultConstructor();
        user.info();
    }
}
