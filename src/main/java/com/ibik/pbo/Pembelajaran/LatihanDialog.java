package com.ibik.pbo.Pembelajaran;

import javax.swing.JOptionPane;

public class LatihanDialog {
    public static void main(String[] args) {
        String nama = JOptionPane.showInputDialog("Masukkan nama lu:");
        JOptionPane.showMessageDialog(null, "Halo, " + nama + "!");

        String teksUmur = JOptionPane.showInputDialog("Umur lu berapa?");
        int umur = Integer.parseInt(teksUmur);

        JOptionPane.showMessageDialog(null,
            "Halo, " + nama + "! Tahun depan umur lu " + (umur + 1));
    }
}
