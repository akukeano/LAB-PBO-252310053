package com.ibik.pbo.Pembelajaran;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AppBukuTelp {
    public static void main(String[] args) {
        // ArrayList 1 dimensi: hanya daftar nama
        ArrayList<String> daftarNama = new ArrayList<>();

        // ArrayList multidimensi: tabel (nama, alamat, telp)
        ArrayList<ArrayList<String>> tabel = new ArrayList<>();

        // Data awal dari tabel di PDF
        tambahKontak(tabel, daftarNama, "Keano",
                "Dramaga cantik residance II, Bogor", "+62 899-9506-210");
        tambahKontak(tabel, daftarNama, "Rafly",
                "Jl.Manunggal, Bogor", "+62 819-3208-0875");
        tambahKontak(tabel, daftarNama, "Bian",
                "Taman Cimanggu Permai, Bogor", "+62 856-9380-0384");

        boolean jalan = true;
        while (jalan) {
            String pilihan = JOptionPane.showInputDialog(
                    "=== BUKU TELEPON ===\n"
                    + "1. Lihat semua data\n"
                    + "2. Tambah data\n"
                    + "3. Keluar\n\n"
                    + "Pilih menu (1-3):");

            if (pilihan == null || pilihan.equals("3")) {
                jalan = false;
            } else if (pilihan.equals("1")) {
                String isi = "";
                for (int i = 0; i < tabel.size(); i++) {
                    ArrayList<String> baris = tabel.get(i);
                    isi = isi + (i + 1) + ". " + baris.get(0) + "\n"
                            + "   Alamat: " + baris.get(1) + "\n"
                            + "   Telp  : " + baris.get(2) + "\n\n";
                }
                JOptionPane.showMessageDialog(null, isi, "Data Buku Telepon",
                        JOptionPane.INFORMATION_MESSAGE);
            } else if (pilihan.equals("2")) {
                String nama = JOptionPane.showInputDialog("Nama lengkap:");
                String alamat = JOptionPane.showInputDialog("Alamat:");
                String telp = JOptionPane.showInputDialog("No Telp:");
                tambahKontak(tabel, daftarNama, nama, alamat, telp);
                JOptionPane.showMessageDialog(null, "Data berhasil ditambah!");
            } else {
                JOptionPane.showMessageDialog(null, "Menu tidak ada!");
            }
        }
    }

    // Method: dipanggil berulang biar kode nggak diulang-ulang
    static void tambahKontak(ArrayList<ArrayList<String>> tabel,
            ArrayList<String> daftarNama,
            String nama, String alamat, String telp) {
        ArrayList<String> baris = new ArrayList<>();
        baris.add(nama);
        baris.add(alamat);
        baris.add(telp);
        tabel.add(baris);
        daftarNama.add(nama);
    }
}