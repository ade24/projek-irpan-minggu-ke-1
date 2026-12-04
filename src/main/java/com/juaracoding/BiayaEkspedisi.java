package com.juaracoding;

import java.util.Scanner;

public class BiayaEkspedisi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double jarak;
        int biaya;

        System.out.println("=== PROGRAM BIAYA EKSPEDISI ===");
        System.out.print("Masukkan jarak pengiriman (km): ");
        jarak = input.nextDouble();

        if (jarak >= 0) {
            if (jarak <= 1) {
                biaya = 10000;
            } else {
                biaya = 10000 + ((int) Math.ceil(jarak - 1) * 5000);
            }

            System.out.println("-----------------------------");
            System.out.println("Jarak Pengiriman : " + jarak + " km");
            System.out.println("Total Biaya      : Rp " + biaya);

        } else {
            System.out.println("Jarak tidak valid!");
        }

        input.close();
    }

}
