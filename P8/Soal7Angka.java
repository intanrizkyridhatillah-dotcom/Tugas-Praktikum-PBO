package P8;

class DeretAngka {
    int[] angka;

    DeretAngka(int[] angka) {
        this.angka = angka;
    }
}

class GeneratorDeret {
    
    void isiBarisan(DeretAngka deret, int nilaiAwal, int pengali) {
        for (int i = 0; i < deret.angka.length; i++) {
            if (i == 0) {
                deret.angka[i] = nilaiAwal;
            } else {
                deret.angka[i] = deret.angka[i - 1] * pengali;
            }
        }
    }
}

public class Soal7Angka {
    public static void main(String[] args) {
        DeretAngka deret = new DeretAngka(new int[5]);
        GeneratorDeret generator = new GeneratorDeret();

        generator.isiBarisan(deret, 6, 2);

        System.out.print("{");
        for (int i = 0; i < deret.angka.length; i++) {
            System.out.print(deret.angka[i]);
            if (i < deret.angka.length - 1) {
                System.out.print(",");
            }
        }
        System.out.println("}");
    }
}