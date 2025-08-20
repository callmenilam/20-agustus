import java.util.Scanner;

public class tugasoperator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // input  untuk nama barang 
       System.out.println("Nama barang:");
       String barang = input.nextLine();
       String a = "======================";
       System.out.println(a);

       //input untuk jumlah harga barang 
       System.out.println("harga"+ barang);
       int hargabarang = input.nextInt();
       System.out.println(a);

       // input jumlah barang 
       System.out.println("jumlah"+ barang );
        int jumlahbarang = input.nextInt();
        System.out.println(a);

       // hitung total 
       int totalhargabarang = hargabarang * jumlahbarang;
        System.out.println("total: " + totalhargabarang);
        System.out.println(a);

        // hitung pembayaran 
        System.out.println(" pembayaran ");
        int pembayaran = input.nextInt();
        System.out.println(a);

        //hitung kembalian 
        int kembalian = pembayaran - totalhargabarang;
        System.out.println("kembalian "+ kembalian);
}
 }
