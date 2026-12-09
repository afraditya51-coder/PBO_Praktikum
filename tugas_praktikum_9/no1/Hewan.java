// Superclass
public class Hewan {
    protected String jenis;
    protected String contoh;

    public Hewan(String jenis, String contoh) {
        this.jenis = jenis;
        this.contoh = contoh;
    }

    public String getJenis() {
        return jenis;
    }

    public String getContoh() {
        return contoh;
    }
}
