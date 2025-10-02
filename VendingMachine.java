import java.util.Scanner;

public class VendingMachineSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input
        String kodeBarang = input.nextLine().toUpperCase();
        int jumlahBarang = input.nextInt();
        double jumlahUang = input.nextDouble();

        // Validasi jumlah barang
        if (jumlahBarang <= 0) {
            System.out.println("Anda tidak melakukan pembelian apapun");
            return;
        }

        String nama = "";
        double harga = 0;
        int stok = 0;

        // Tentukan barang berdasarkan kode
        switch (kodeBarang) {
            case "A":
                nama = "susu";
                harga = 7500;
                stok = 3;
                break;
            case "B":
                nama = "snack";
                harga = 10000;
                stok = 4;
                break;
            case "C":
                nama = "air mineral";
                harga = 6500;
                stok = 1;
                break;
            default:
                System.out.println("Kode barang tidak valid");
                return;
        }

        // Cek stok
        if (jumlahBarang > stok) {
            System.out.println("Stok tidak mencukupi");
            return;
        }

        // Hitung total harga
        double total = harga * jumlahBarang;

        // Cek uang
        if (jumlahUang < total) {
            System.out.println("Uang anda tidak cukup");
        } else {
            double kembalian = jumlahUang - total;
            System.out.printf("Kamu sudah beli %s, dan mendapat kembalian sejumlah Rp%,.2f%n",
                    nama, kembalian);
        }
    }
}
