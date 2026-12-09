public class Main {
    public static void main(String[] args) {
        Komik komik = new Komik(200, "Naruto", "Masashi Kishimoto");
        Games games = new Games(40, "Minecraft", "Markus Persson");

        System.out.println("=== Info Komik ===");
        komik.getInfoProduk();

        System.out.println("\n=== Info Games ===");
        games.getInfoProduk();
    }
}
