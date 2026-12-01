package P8;

import java.util.Scanner;

class Faktorial {
    long hitung(int n) {
        long hasil = 1;
        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }
}

public class Soal1Faktorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Faktorial f = new Faktorial();

        System.out.print("Masukkan bilangan bulat: ");
        int n = sc.nextInt();

        System.out.println("Faktorial dari " + n + " = " + f.hitung(n));
        sc.close();
    }
}