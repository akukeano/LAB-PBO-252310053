package com.ibik.pbo.Pembelajaran;

import java.util.ArrayList;

public class LatihanList {
    public static void main(String[] args) {
        ArrayList<String> daftarNama = new ArrayList<>();

        daftarNama.add("Rafly");
        daftarNama.add("Keano");
        daftarNama.add("Bian");

        System.out.println("Jumlah: " + daftarNama.size());
        System.out.println("Yang pertama: " + daftarNama.get(0));
        System.out.println("Yang ketiga: " + daftarNama.get(2));

        for (String nama : daftarNama) {
            System.out.println("Nama: " + nama);
        }
    }
}