import java.util.Scanner;

public class belanjabarang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan nama barang 1 : ");
        String barang1 = input.nextLine();
        System.out.println("Maukkan nama barang 2 : ");
        String barang2 = input.nextLine();

        System.out.println("Masukkan harga barang 1 : ");
        int harga1 = input.nextInt();
        System.out.println("Masukkan harga  barang 2 : ");
        int harga2 = input.nextInt();

        System.out.println("Jumlah barang 1 yang akan di beli : ");
        int JumlahBarang1 = input.nextInt();
        System.out.println("Jumlah barang 2 yang akan di beli : ");
        int JumlahBarang2 = input.nextInt();

        System.out.println("Masukkan nominal Pembayaran : ");
        int bayar1 = input.nextInt();
        //hasil perkalian
        int kali1 = harga1*JumlahBarang1;
        int kali2 = harga2*JumlahBarang2;
        //hasil penambahan 2 barang Gebu0la
        int jumlah = kali1+kali2;
        //uang kembalian nya B8q
        int kembalian = bayar1-jumlah;
        
        System.out.println("Barang 1 yang kamu beli adalah : "+barang1 + " dengan jumlah : " +JumlahBarang1);
        System.out.println("Barang 2 yang kamu beli adalah : "+barang2 + " dengan jumlah : " +JumlahBarang2);
        System.out.println("Harga barang 1 : "+harga1);
        System.out.println("Harga Barang 2 : "+harga2);
        System.out.println("Total harga yang harus di bayar : "+jumlah);
        System.out.println("Pembayaran : "+bayar1);
        System.out.println("Total pembayaran : "+kembalian);


    }

    
}
