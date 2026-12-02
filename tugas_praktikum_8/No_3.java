package tugas_praktikum_8;

import java.util.Scanner;

class KonversiBiner{
    private int angka;
    
    KonversiBiner(int angka){
        this.angka = angka;
    }
    
    String keBiner(){
        if (angka == 0) return "0";
        StringBuilder sb = new StringBuilder();
        int n = angka;
        while (n > 0){
            sb.insert(0, n% 2);
            n /=2;
        }
        return sb.toString();
    }
}

public class No_3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukan Bilangan Bulat : ");
        int n = in.nextInt();
        
        KonversiBiner k = new KonversiBiner(n);
        System.out.println(n + " dalam Biner = " + k.keBiner());
    }
}
