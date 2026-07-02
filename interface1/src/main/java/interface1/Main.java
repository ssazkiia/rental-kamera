package interface1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // membuat objek HP
        Phone redmiNote8 = new Xiaomi();

        // membuat objek user
        PhoneUser dian = new PhoneUser(redmiNote8);

        dian.turnOnThePhone(); // nyalakan HP dulu

        Scanner input = new Scanner(System.in);
        String aksi;

        while (true) {
            System.out.println("=== APLIKASI INTERFACE ===");
            System.out.println("[1] Nyalakan HP");
            System.out.println("[2] Matikan HP");
            System.out.println("[3] Perbesar Volume");
            System.out.println("[4] Kecilkan Volume");
            System.out.println("[0] Keluar");
            System.out.print("Pilih aksi > ");
            aksi = input.nextLine();

            switch (aksi) {
                case "1":
                    dian.turnOnThePhone();
                    break;
                case "2":
                    dian.turnOffThePhone();
                    break;
                case "3":
                    dian.makePhoneLouder();
                    break;
                case "4":
                    dian.makePhoneSilent();
                    break;
                case "0":
                    System.exit(0);
                    break;
                default:
                    System.out.println("Kamu memilih aksi yang salah!");
            }
        }
    }
}
