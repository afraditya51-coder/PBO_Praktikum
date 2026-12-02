package tugas_praktikum_8;

import java.util.Scanner;

class HasilRata{
    private double jumlah;
    private double rataRata;
    
    HasilRata(double jumlah, double rataRata){
        this.jumlah = jumlah;
        this.rataRata = rataRata;
    }
    
    double getJumlah(){
        return jumlah;
    }
    
    double getrataRata(){
        return rataRata;
    }
}

class KumpulanNilai{
    private double[] nilai;
    
    KumpulanNilai(double[] nilai){
        this.nilai = nilai;
    }
    
    HasilRata hitungRataRata(){
        double total = 0;
        for (double v : nilai){
            total += v;
        }
        return new HasilRata(total, total / nilai.length);
    }
}

public class No_6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Banyak Nilai : ");
        int n = in.nextInt();
        
        double[] data = new double[n];
        for (int i=0; i<n; i++){
            System.out.print("Nilai ke-" + (i+1) + ": ");
            data[i] = in.nextDouble();
        }
        
        KumpulanNilai kn = new KumpulanNilai(data);
        HasilRata hasil = kn.hitungRataRata();
        
        System.out.println("Jumlah      : " + hasil.getJumlah());
        System.out.println("Rata-rata   : " + hasil.getrataRata());
    }
}
