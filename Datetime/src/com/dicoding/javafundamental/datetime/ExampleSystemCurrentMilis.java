package com.dicoding.javafundamental.datetime;

public class ExampleSystemCurrentMilis {
    public static void main(String[] args) {
        long timeNow = System.currentTimeMillis();

        System.out.println("Waktu sekarang adalah " + timeNow+ " milliseconds sejak 1 Januari 1970");
    }
}
