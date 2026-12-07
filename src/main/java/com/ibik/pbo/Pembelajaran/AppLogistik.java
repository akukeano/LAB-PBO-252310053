package com.ibik.pbo.Pembelajaran;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AppLogistik {

    // Tanya teks. Kalau Cancel -> konfirmasi keluar.
    // Return null kalau user Cancel tapi memilih NO (kembali ke program).
    static String tanya(String pesan) {
        String hasil = JOptionPane.showInputDialog(pesan);
        if (hasil == null) {
            int jawab = JOptionPane.showConfirmDialog(null,
                    "Apakah anda ingin keluar ?", "Konfirmasi",
                    JOptionPane.YES_NO_OPTION);
            if (jawab == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
        return hasil;
    }

    // Tanya angka. Ulang terus sampai valid. Return null kalau Cancel -> NO.
    static Integer tanyaAngka(String pesan) {
        while (true) {
            String teks = tanya(pesan);
            if (teks == null) {
                return null;
            }
            try {
                return Integer.parseInt(teks.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Masukan angka",
                        "Error Info", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        ArrayList<ArrayList<String>> pesanan = new ArrayList<>();
        int nomorUrut = 1;

        boolean jalan = true;
        while (jalan) {
            String pilihan = tanya(
                    "=== PT. XYZ LOGISTIK ===\n"
                    + "1. Input pesanan\n"
                    + "2. Lacak pesanan (nomor resi)\n"
                    + "3. Keluar\n\n"
                    + "Pilih menu (1-3):");

            if (pilihan == null) {
                continue;   // Cancel lalu NO: balik ke menu
            }

            if (pilihan.equals("3")) {
                jalan = false;

            } else if (pilihan.equals("1")) {
                String pengirim = tanya("Nama pengirim:");
                if (pengirim == null) continue;
                String tujuan = tanya("Kota tujuan:");
                if (tujuan == null) continue;
                Integer berat = tanyaAngka("Berat barang (gram):");
                if (berat == null) continue;
                Integer jarak = tanyaAngka("Jarak tujuan (km):");
                if (jarak == null) continue;

                int blokBerat = (berat + 99) / 100;
                int blokJarak = (jarak + 9) / 10;
                int biayaBerat = blokBerat * 5000;
                int biayaJarak = blokJarak * 8000;
                int total = biayaBerat + biayaJarak;

                String resi = String.format("XYZ%03d", nomorUrut);
                nomorUrut++;

                ArrayList<String> baris = new ArrayList<>();
                baris.add(resi);
                baris.add(pengirim);
                baris.add(tujuan);
                baris.add(String.valueOf(berat));
                baris.add(String.valueOf(jarak));
                baris.add(String.valueOf(total));
                pesanan.add(baris);

                JOptionPane.showMessageDialog(null,
                        "Pesanan tersimpan!\n\n"
                        + "No. Resi : " + resi + "\n"
                        + "Biaya berat (" + blokBerat + " x Rp 5.000) : Rp " + biayaBerat + "\n"
                        + "Biaya jarak (" + blokJarak + " x Rp 8.000) : Rp " + biayaJarak + "\n"
                        + "TOTAL : Rp " + total);

            } else if (pilihan.equals("2")) {
                // Aturan c: belum ada pesanan -> tidak bisa tracking
                if (pesanan.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Belum ada pesanan. Input pesanan dulu.",
                            "Error Info", JOptionPane.ERROR_MESSAGE);
                    continue;
                }

                String cari = tanya("Masukkan nomor resi:");
                if (cari == null) continue;

                boolean ketemu = false;
                for (ArrayList<String> baris : pesanan) {
                    if (baris.get(0).equalsIgnoreCase(cari.trim())) {
                        JOptionPane.showMessageDialog(null,
                                "Resi    : " + baris.get(0) + "\n"
                                + "Pengirim: " + baris.get(1) + "\n"
                                + "Tujuan  : " + baris.get(2) + "\n"
                                + "Berat   : " + baris.get(3) + " gr\n"
                                + "Jarak   : " + baris.get(4) + " km\n"
                                + "Total   : Rp " + baris.get(5) + "\n"
                                + "Status  : Dalam pengiriman");
                        ketemu = true;
                    }
                }

                // Aturan d
                if (!ketemu) {
                    JOptionPane.showMessageDialog(null, "Data tidak ditemukan",
                            "Error Info", JOptionPane.ERROR_MESSAGE);
                }

            } else {
                JOptionPane.showMessageDialog(null, "Menu tidak ada!");
            }
        }
    }
}