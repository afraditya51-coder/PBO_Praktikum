package tugas_praktikum_8;

class PersegiPanjang{
    private double panjang;
    private double lebar;
    
    PersegiPanjang(double panjang, double lebar){
        this.panjang = panjang;
        this.lebar = lebar;
    }
    
    double luas(){
        return panjang * lebar;
    }
    
    double luasSelisih(PersegiPanjang dalam){
        return this.luas() - dalam.luas();
    }
}

public class No_5 {
    public static void main(String[] args) {
        PersegiPanjang luar = new PersegiPanjang(10, 5);
        PersegiPanjang putih = new PersegiPanjang(8, 4);
        
        System.out.println("Luas persegi panjagn luar   = " + luar.luas());
        System.out.println("Luas persegi panjagn putih  = " + putih.luas());
        System.out.println("Luas bidang hitam           = " + luar.luasSelisih(putih));
    }
}
