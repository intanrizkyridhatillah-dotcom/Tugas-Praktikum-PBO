package P8;

class Kasir {
    double hargaBarang;
    int jumlahBarang;
    double diskonPersen;
    double totalBayar;

    
    Kasir(double hargaBarang) {
        this(hargaBarang, 1, 0);
    }

    Kasir(double hargaBarang, int jumlahBarang) {
        this(hargaBarang, jumlahBarang, 0);
    }

    
    Kasir(double hargaBarang, int jumlahBarang, double diskonPersen) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskonPersen = diskonPersen;

        double subtotal = this.hargaBarang * this.jumlahBarang;
        double potongan = subtotal * (this.diskonPersen / 100.0);
        this.totalBayar = subtotal - potongan;
    }

    void tampilStruk(String judulKasus) {
        System.out.println("=== " + judulKasus + " ===");
        System.out.println("Harga Barang : Rp" + hargaBarang);
        System.out.println("Jumlah Barang: " + jumlahBarang);
        System.out.println("Diskon       : " + diskonPersen + "%");
        System.out.println("Total Bayar  : Rp" + totalBayar);
        System.out.println();
    }
}

public class Soal4Kasir {
    public static void main(String[] args) {
        Kasir k1 = new Kasir(15000);
        Kasir k2 = new Kasir(15000, 3);
        Kasir k3 = new Kasir(15000, 3, 10);

        k1.tampilStruk("Input Harga Saja");
        k2.tampilStruk("Input Harga & Jumlah");
        k3.tampilStruk("Input Lengkap dengan Diskon");
    }
}