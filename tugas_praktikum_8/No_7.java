package tugas_praktikum_8;

class Barisan{
    void tampil(int[] data){
        System.out.print("Barisan : {");
        for (int i=0;i<data.length; i++){
            System.out.print(data[i]);
            if (i<data.length-1) System.out.print(", ");
        }
        System.out.println("}");
    }
}

public class No_7 {
    public static void main(String[] args) {
        int[] angka = {6,12, 24, 48, 96};
        
        Barisan b = new Barisan();
        b.tampil(angka);
    }
}
