package Eksepsi;

public class AgeAssert {
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Masukkan umur sebagai parameter");
            return;
        }

        int age = Integer.parseInt(args[0]);
        assert age > 0;

        if (age >= 18) {
            System.out.println("Congrats! You're an adult! =)");
        }
    }
}
