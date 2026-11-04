
package Pembelajaran4Array;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Latihan03 {

    public static void main(String[] args) {

        ArrayList<ArrayList<String>> data = new ArrayList<>();

        String[] judul = {"Nama Lengkap", "Alamat", "No Telp"};

        // Mengisi data menggunakan JOptionPane
        for (int i = 0; i < 3; i++) {

            ArrayList<String> baris = new ArrayList<>();

            for (int j = 0; j < 3; j++) {

                String nilai = JOptionPane.showInputDialog(
                    "Data ke-" + (i + 1) + "\nMasukkan " + judul[j]
                );

                baris.add(nilai);
            }

            data.add(baris);
        }

        // Menampilkan seluruh data
        String hasil = "DATA MAHASISWA\n\n";

        for (int i = 0; i < 3; i++) {

            hasil += "Data ke-" + (i + 1) + "\n";

            for (int j = 0; j < 3; j++) {

                hasil += judul[j] + " : "
                      + data.get(i).get(j) + "\n";
            }

            hasil += "\n";
        }

        JOptionPane.showMessageDialog(null, hasil);
    }
}

