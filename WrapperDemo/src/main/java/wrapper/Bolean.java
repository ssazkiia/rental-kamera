package wrapper;

public class Bolean {
    public static void main(String[] args) {
        int A = 100;
        int B = 30;

        boolean Ib = A > B;
        boolean Ik = A < B;
        boolean Ibs = A >= B;
        boolean Iks = A <= B;
        boolean sm = A == B;
        boolean tsm = A != B;

        System.out.println(A + " > " + B + " => " + Ib);
        System.out.println(A + " < " + B + " => " + Ik);
        System.out.println(A + " >= " + B + " => " + Ibs);
        System.out.println(A + " <= " + B + " => " + Iks);
        System.out.println(A + " = " + B + " => " + sm);
        System.out.println(A + " != " + B + " => " + tsm);
    }
}
