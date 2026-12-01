package P8;

import java.util.Scanner;

class Pangkat {
    long hitung(int basis, int eksponen) {
        long hasil = 1;
        for (int i = 1; i <= eksponen; i++) {
            hasil *= basis;
        }
        return hasil;
    }
}

public class Soal2NilaiPangkat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pangkat p = new Pangkat();

        System.out.print("Masukkan angka dasar : ");
        int basis = sc.nextInt();
        System.out.print("Masukkan pangkat     : ");
        int eksponen = sc.nextInt();

        System.out.println(basis + "^" + eksponen + " = " + p.hitung(basis, eksponen));
        sc.close();
    }
}