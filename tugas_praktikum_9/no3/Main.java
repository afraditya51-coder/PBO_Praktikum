public class Main {
    public static void main(String[] args) {
        Kubus kubus = new Kubus(5);

        System.out.println("Sisi kubus   : " + kubus.getSisi());
        System.out.println("Volume kubus : " + kubus.hitungVolume());

        kubus.setSisi(8);
        System.out.println("\nSisi diubah  : " + kubus.getSisi());
        System.out.println("Volume kubus : " + kubus.hitungVolume());
    }
}
