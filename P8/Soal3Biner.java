package P8;

import java.util.Scanner;

class KonversiBiner {
    String keBiner(int angka) {
        if (angka == 0) {
            return "0";
        }
        String biner = "";
        int sisaAngka = angka;
        while (sisaAngka > 0) {
            biner = (sisaAngka % 2) + biner;
            sisaAngka /= 2;
        }
        return biner;
    }
}

public class Soal3Biner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        KonversiBiner kb = new KonversiBiner();

        System.out.print("Masukkan bilangan bulat: ");
        int angka = sc.nextInt();

        System.out.println("Biner dari " + angka + " = " + kb.keBiner(angka));
        sc.close();
    }
}