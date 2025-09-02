package com.dicoding.javafundamental.accessmodifier.package3;

public class Main {
    public static void main(String[] args) {
        System.out.println("Nilai dari 'Perhitungan Nilai' = " + Perhitungan.nilai);

        for (int x = 0; x < 5; x++) {
            new Perhitungan();
        }

        System.out.println("Nilai dari 'Perhitungan Nilai' sekarang = " + Perhitungan.nilai);

        System.out.println("Nilai dari 'getNilai' = " + Perhitungan.getNilai());

    }
}
