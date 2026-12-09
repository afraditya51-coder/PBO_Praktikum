public class Kubus {
    // private: hanya bisa diakses di dalam kelas ini
    private double sisi;

    public Kubus(double sisi) {
        this.sisi = sisi;
    }

    // public: getter & setter
    public double getSisi() {
        return sisi;
    }

    public void setSisi(double sisi) {
        this.sisi = sisi;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}
