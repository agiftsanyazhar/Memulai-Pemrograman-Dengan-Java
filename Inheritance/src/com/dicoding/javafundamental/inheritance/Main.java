package com.dicoding.javafundamental.inheritance;

public class Main {
    public static void main(String[] args) {
        Hewan hewan = new Hewan();
        System.out.println("Apakah hewan adalah 'Object?' " + (hewan instanceof Object));
        System.out.println("Apakah hewan adalah 'Hewan?' " + (hewan instanceof Hewan));
        System.out.println("Apakah hewan adalah 'Kucing?' " + (hewan instanceof Kucing));

        System.out.println("------------------------");

        Kucing kucing = new Kucing();
        System.out.println("Apakah hewan adalah 'Object?' " + (kucing instanceof Object));
        System.out.println("Apakah kucing adalah 'Hewan?' " + (kucing instanceof Hewan));
        System.out.println("Apakah kucing adalah 'Kucing?' " + (kucing instanceof Kucing));

        System.out.println("------------------------");

        hewan.makan();
        kucing.makan();
        kucing.makan("daging ikan");

        System.out.println("------------------------");

        Kucing meow = new Kucing("Ocicat", "tropis");
        Kucing puss = new Kucing("Ocicat", "subtropis");
        Kucing popo = new Kucing("Anggora", "subtropis");

        System.out.println(meow.toString());
        System.out.println(puss.toString());
        System.out.println(popo.toString());

        System.out.println("meow equals puss? " + meow.equals(puss));
        System.out.println("meow equals popo? " + meow.equals(popo));

        System.out.println("------------------------");

        Object o = new Kucing();
        Hewan h = new Kucing();
        Kucing k = new Kucing();

        h.makan();
        k.makan();

        Object object = k;
        Object hewanK = k;

        // hewanK.makan();

        // Kucing kucingk = (Kucing) h;
        // kucing.makan();

        // Hewan harimau = new Hewan();
        // Kucing anggora = (Kucing) harimau;
    }
}
