package enumerasi;

public class Bulan {
    private String name;
    private int hari;

    private Bulan(String name, int hari) {
        this.name = name;
        this.hari = hari;
    }

    public static final Bulan JANUARY = new Bulan("Januari", 31);
    public static final Bulan FEBRUARY = new Bulan("Februari", 28);
    public static final Bulan MARCH = new Bulan("Maret", 31);

    @Override
    public String toString() {
        return "Bulan{" +
                "name='" + name + '\'' +
                ", hari=" + hari +
                '}';
    }
}
