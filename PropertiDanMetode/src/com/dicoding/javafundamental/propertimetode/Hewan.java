package com.dicoding.javafundamental.propertimetode;

public class Hewan {
    double tinggi = 30;
    double berat = 3;
    int umur;

    Hewan(int umur) {
        this.umur = umur;
    }

    void lari() {
        System.out.println("Hewan berlari...");
    }

    void jalan() {
        System.out.println("Hewan berjalan...");
    }

    void makan() {
        System.out.println("Hewan sedang makan...");
    }

    double getTinggi() {
        return tinggi;
    }

    double getBerat() {
        return berat;
    }

    int getUmur() {
        return umur;
    }
}
