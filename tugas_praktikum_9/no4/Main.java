public class Main {
    public static void main(String[] args) {
        Kucing kucing = new Kucing("Tom");

        System.out.println("Nama hewan: " + kucing.display());
        kucing.makan();
    }
}
