package com.juaracoding;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class VoucherExpiryValidator {
    public static void main(String[] args) {
        String voucherExpiryText = "15-10-2026"; // Format: dd-MM-yyyy
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate expiryDate = LocalDate.parse(voucherExpiryText, formatter);
        LocalDate today = LocalDate.now(); // Misal: 2026-10-08
        System.out.println("Tanggal Hari Ini : " + today);
        System.out.println("Masa Berlaku Voucher : " + expiryDate);
        // Validasi Expiry
        if (today.isBefore(expiryDate) | today.isEqual(expiryDate)) {
            long remainingDays = ChronoUnit.DAYS.between(today, expiryDate);
            System.out.println("Status Voucher : [VALID] Sisa masa aktif: " +
                    remainingDays + " hari.");
        } else {
            System.out.println("Status Voucher : [EXPIRED] Voucher sudah kedaluwarsa!");
        }
    }
}