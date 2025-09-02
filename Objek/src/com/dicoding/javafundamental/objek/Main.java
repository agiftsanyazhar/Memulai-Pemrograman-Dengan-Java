package com.dicoding.javafundamental.objek;

public class Main {
    public static void main(String[] args) {
        Hewan elang = new Hewan("Elang");
        elang.beratHewan(5);
        elang.jumlahKakiHewan(2);
        elang.cetakHewan();

        Hewan kucing = new Hewan("Kucing");
        kucing.beratHewan(2);
        kucing.jumlahKakiHewan(4);
        kucing.cetakHewan();
    }
}
