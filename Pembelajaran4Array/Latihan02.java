
package Pembelajaran4Array;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Latihan02 {

    public static void main(String[] args) {

        ArrayList<ArrayList<Integer>> matriksA = new ArrayList<>();
        ArrayList<ArrayList<Integer>> matriksB = new ArrayList<>();
        ArrayList<ArrayList<Integer>> matriksC = new ArrayList<>();

        // Input Matriks A
        for (int i = 0; i < 2; i++) {
            ArrayList<Integer> baris = new ArrayList<>();

            for (int j = 0; j < 2; j++) {
                int nilai = Integer.parseInt(
                    JOptionPane.showInputDialog(
                        "Masukkan nilai Matriks A [" + i + "][" + j + "]"
                    )
                );

                baris.add(nilai);
            }

            matriksA.add(baris);
        }

        // Input Matriks B
        for (int i = 0; i < 2; i++) {
            ArrayList<Integer> baris = new ArrayList<>();

            for (int j = 0; j < 2; j++) {
                int nilai = Integer.parseInt(
                    JOptionPane.showInputDialog(
                        "Masukkan nilai Matriks B [" + i + "][" + j + "]"
                    )
                );

                baris.add(nilai);
            }

            matriksB.add(baris);
        }

        // Perkalian Matriks A dan B
        for (int i = 0; i < 2; i++) {
            ArrayList<Integer> baris = new ArrayList<>();

            for (int j = 0; j < 2; j++) {
                int jumlah = 0;

                for (int k = 0; k < 2; k++) {
                    jumlah += matriksA.get(i).get(k)
                            * matriksB.get(k).get(j);
                }

                baris.add(jumlah);
            }

            matriksC.add(baris);
        }

        // Menampilkan Matriks A
        String hasil = "Matriks A:\n";

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                hasil += matriksA.get(i).get(j) + "\t";
            }
            hasil += "\n";
        }

        // Menampilkan Matriks B
        hasil += "\nMatriks B:\n";

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                hasil += matriksB.get(i).get(j) + "\t";
            }
            hasil += "\n";
        }

        // Menampilkan Matriks C
        hasil += "\nMatriks C = A x B:\n";

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                hasil += matriksC.get(i).get(j) + "\t";
            }
            hasil += "\n";
        }

        JOptionPane.showMessageDialog(null, hasil);
    }
}
