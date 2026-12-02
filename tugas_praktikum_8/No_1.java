package tugas_praktikum_8;

import java.util.Scanner;

class Faktorial {
    private int n;
    
    Faktorial(int n) {
        this.n = n;
    }
    
    long hitung() {
        long hasil = 1;
        for (int i = 2; i<=n; i++){
            hasil *= i;
        }
        return hasil;
    }
}
        
public class No_1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukan Angka : ");
        int n = in.nextInt();
        
        Faktorial f = new Faktorial(n);
        System.out.println(n + "! = " + f.hitung());
    }
}
