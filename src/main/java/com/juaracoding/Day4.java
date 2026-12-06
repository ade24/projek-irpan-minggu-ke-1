package com.juaracoding;

public class Day4 {

    public static void main(String[] args) {
        StringBuilder testlog = new StringBuilder();
        // Penggunaan StringBuilder untuk membangun Log Uji Efisien
        StringBuilder testLog = new StringBuilder();
        testLog.append("[INFO] Step 1: Buka Halaman Checkout\n");
        testLog.append("[INFO] testingStep 2: Input Data Pengiriman\n");
        testLog.append("[INFO] Step 3: Klik Tombol Bayar Sekarang\n");
        String finalLog = testLog.toString();
        System.out.println(finalLog);

        // 1. Menghilangkan spasi liar dari teks UI
        String rawHeader = " Selamat Datang di Portal Pembayaran \n ";
        String cleanHeader = rawHeader.strip(); // Rekomendasi Java 11+ (mendukungunicode whitespace)
        System.out.println("Clean Header: [" + cleanHeader + "]");

        // 2. Substring untuk mengambil Nomor Invoice
        String invoiceText = "Nomor Transaksi: INV-202610-8891 (Telah Dibayar)";
        int startIndex = invoiceText.indexOf("INV-");
        int endIndex = invoiceText.indexOf(" (");
        String invoiceId = invoiceText.substring(startIndex, endIndex);
        System.out.println("Extracted Invoice ID: " + invoiceId);

        // 3. Split Data Respons CSV
        String csvRow = "TC-101;UserCheckout;PASS;245ms";
        String[] columns = csvRow.split(";");
        System.out.println("Test ID : " + columns[0]);
        System.out.println("Test Name : " + columns[1]);
        System.out.println("Status : " + columns[2]);
        System.out.println("Duration : " + columns[3]);

    }
}
