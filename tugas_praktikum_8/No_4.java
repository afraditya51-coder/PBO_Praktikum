package tugas_praktikum_8;

import java.util.Scanner;

class Kasir{
    private double hargaBarang;
    private int jumlahBarang;
    private double diskon;
    
    Kasir(double hargaBarang){
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
    }
    
    Kasir(double hargaBarang, int jumlahBarang){
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
    }
    
    Kasir(double hargaBarang, int jumlahBarang, double diskon){
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
    }
    
    double hitungTotal(){
        double subtotal = hargaBarang * jumlahBarang;
        return subtotal - (subtotal * diskon / 100);
    }
}

public class No_4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Pilih data yang diisi : ");
        System.out.println("1. Harga Barang saja");
        System.out.println("2. Harga barang dan jumlah barang");
        System.out.println("3. Lengkap (harga, jumlah, diskon");
        System.out.print("Pilihan : ");
        int pilih = in.nextInt();
        
        System.out.print("Harga barang :");
        double harga = in.nextDouble();
        
        Kasir k;
        if (pilih == 1){
            k = new Kasir(harga);
        } else if (pilih == 2){
            System.out.print("Jumlah barang : ");
            int jumlah = in.nextInt();
            k = new Kasir(harga, jumlah);
        } else {
            System.out.print("Jumlah barang :");
            int jumlah = in.nextInt();
            System.out.print("Diskon (%): ");
            double diskon = in.nextDouble();
            k = new Kasir(harga, jumlah, diskon);
        }
        
        System.out.println("Total Harga = Rp " + k.hitungTotal());
    }
}
