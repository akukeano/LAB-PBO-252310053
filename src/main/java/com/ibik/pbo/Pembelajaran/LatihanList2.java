package com.ibik.pbo.Pembelajaran;

import java.util.ArrayList;

public class LatihanList2 {
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> tabel = new ArrayList<>();

        ArrayList<String> baris1 = new ArrayList<>();
        baris1.add("Keano");
        baris1.add("Bogor");
        baris1.add("0899");

        ArrayList<String> baris2 = new ArrayList<>();
        baris2.add("Rafly");
        baris2.add("Jakarta");
        baris2.add("0819");

        tabel.add(baris1);
        tabel.add(baris2);

        System.out.println("Jumlah baris: " + tabel.size());
        System.out.println("Nama di baris 2: " + tabel.get(1).get(0));

        for (ArrayList<String> baris : tabel) {
            System.out.println(baris.get(0) + " | " + baris.get(1) + " | " + baris.get(2));
        }
    }
}