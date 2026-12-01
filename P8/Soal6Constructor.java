package P8;

class DataNilai {
    double[] nilai;
    double rataRata;

    DataNilai(double[] nilai) {
        this.nilai = nilai;
    }
}

class PengolahNilai {

    DataNilai hitungRataRata(DataNilai data) {
        double total = 0;
        for (double n : data.nilai) {
            total += n;
        }
        data.rataRata = total / data.nilai.length;
        return data;
    }
}

public class Soal6Constructor {
    public static void main(String[] args) {
        double[] daftarNilai = {80, 85, 90, 75, 95};
        DataNilai inputData = new DataNilai(daftarNilai);

        PengolahNilai pengolah = new PengolahNilai();
        DataNilai hasilObjek = pengolah.hitungRataRata(inputData);

        System.out.println("Rata-rata nilai = " + hasilObjek.rataRata);
    }
}