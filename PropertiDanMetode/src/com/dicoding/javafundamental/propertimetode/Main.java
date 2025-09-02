package com.dicoding.javafundamental.propertimetode;

public class Main {
    public static void main(String[] args) {
        Hewan kucing = new Hewan(2);
        kucing.lari();
        kucing.jalan();
        kucing.makan();

        System.out.println("Umur kucing adalah " + kucing.getUmur() + " tahun");

        // Perhitungan indeks massa tubuh (BMI)
        // berat(kg) / (tinggi(m) * tinggi(m))
        double bmi = kucing.getBerat() / ((kucing.getTinggi() * 0.01) * (kucing.getTinggi() * 0.01));
        System.out.println("Indeks massa tubuh kucing adalah " + bmi);
    }
}
