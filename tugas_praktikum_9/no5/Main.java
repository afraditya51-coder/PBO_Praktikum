public class Main {
    public static void main(String[] args) {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games games = new Games("Minecraft", "Markus Persson");

        System.out.println("=== Info Komik ===");
        komik.getInfoProduk();

        System.out.println("\n=== Info Games ===");
        games.getInfoProduk();
    }
}
