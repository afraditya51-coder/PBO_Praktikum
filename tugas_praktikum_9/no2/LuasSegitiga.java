public class LuasSegitiga extends Segitiga {

    public LuasSegitiga(double alas, double tinggi) {
        super(alas, tinggi);
    }

    public double hitungLuas() {
        // mengakses atribut protected dari superclass
        return 0.5 * alas * tinggi;
    }
}
