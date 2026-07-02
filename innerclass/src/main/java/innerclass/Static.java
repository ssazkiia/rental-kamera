package innerclass;

// Outer Class / Kelas Luar
public class Static {

    // Static Inner Class
    private static class Programming {
        private String language;

        private void setLanguage(String language) {
            this.language = language;
        }

        private String getLanguage() {
            return language;
        }
    }

    public static void main(String[] args) {

        // Membuat instance dari static inner class
        Static.Programming myLanguage = new Static.Programming();

        // Memasukkan nilai
        myLanguage.setLanguage("Java");

        // Menampilkan output
        System.out.println("Saya Sedang Mempelajari: " + myLanguage.getLanguage());
    }
}
