package pbo1_p6_tugasindividu;

public class LiteralStringConcat {
    public static void main(String[] args) {
        String string1 = "Saya belajar ";
        String string2 = "concat di Java";

        String result = string1.concat(string2);
        System.out.println(result);

        String myWebSite = "Saya".concat(" akan").concat(" belajar").concat(" sungguh-sungguh");
        System.out.println(myWebSite);
    }
}
