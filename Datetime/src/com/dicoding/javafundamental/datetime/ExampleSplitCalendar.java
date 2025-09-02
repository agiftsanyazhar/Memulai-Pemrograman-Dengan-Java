package com.dicoding.javafundamental.datetime;

import java.util.Calendar;

public class ExampleSplitCalendar {
    public static void main(String[] args) {
        Calendar calendar = Calendar.getInstance();

        System.out.println("Waktu sekarang adalah " + calendar.getTime());
        System.out.println("Tanggal sekarang adalah " + calendar.get(Calendar.DATE));
        System.out.println("Bulan sekarang adalah " + (calendar.get(Calendar.MONTH) + 1));
        System.out.println("Tahun sekarang adalah " + calendar.get(Calendar.YEAR));
    }
}
