package P8;

class Bidang {
    int panjangLuar;
    int lebarLuar;
    int panjangDalam;
    int lebarDalam;

    Bidang(int panjangLuar, int lebarLuar, int panjangDalam, int lebarDalam) {
        this.panjangLuar = panjangLuar;
        this.lebarLuar = lebarLuar;
        this.panjangDalam = panjangDalam;
        this.lebarDalam = lebarDalam;
    }
}

class KalkulatorBidang {
    
    int hitungLuasHitam(Bidang b) {
        int luasLuar = b.panjangLuar * b.lebarLuar;
        int luasDalam = b.panjangDalam * b.lebarDalam;
        return luasLuar - luasDalam;
    }
}

public class Soal5LuasBidang {
    public static void main(String[] args) {
        Bidang bidang = new Bidang(10, 5, 8, 4);
        KalkulatorBidang kalkulator = new KalkulatorBidang();

        int luasHitam = kalkulator.hitungLuasHitam(bidang);
        System.out.println("Luas bidang berwarna hitam = " + luasHitam);
    }
}