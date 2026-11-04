
package Pembelajaran4Array;

import java.util.ArrayList;
import java.util.Collections;
import javax.swing.JOptionPane;

public class Latihan04 {

    public static void main(String[] args) {

        ArrayList<ArrayList<String>> data = new ArrayList<>();

        String[] judul = {"Nama Lengkap", "Alamat", "No Telp"};

        // Input data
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

        // Mengurutkan data berdasarkan Nama Lengkap (Ascending)
        for (int i = 0; i < data.size() - 1; i++) {

            for (int j = 0; j < data.size() - 1 - i; j++) {

                if (data.get(j).get(0).compareToIgnoreCase(
                    data.get(j + 1).get(0)) > 0) {

                    ArrayList<String> sementara = data.get(j);

                    data.set(j, data.get(j + 1));

                    data.set(j + 1, sementara);
                }
            }
        }

        // Menampilkan data yang sudah diurutkan
        String hasil = "DATA MAHASISWA (ASCENDING)\n\n";

        for (int i = 0; i < data.size(); i++) {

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

