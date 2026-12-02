package tugas_praktikum_8;

import java.util.Scanner;

class Pangkat {
    private double basis;
    private int eksponen;
    
    Pangkat(double basis, int eksponen) {
        this.basis = basis;
        this.eksponen = eksponen;
    }
    
    double hitung(){
        double hasil = 1;
        for (int i=0; i < Math.abs(eksponen); i++){
            hasil *= basis;
        }
        return eksponen < 0 ? 1 / hasil : hasil;
    }
}

public class No_2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukan Angka (basis) : ");
        double basis = in.nextDouble();
        System.out.print("Masukan Pangkat : ");
        int eksponen = in.nextInt();
        
        Pangkat p = new Pangkat(basis, eksponen);
        System.out.println(basis + " ^ " + eksponen + " = " + p.hitung());
    }
}
