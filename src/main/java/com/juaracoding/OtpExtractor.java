package com.juaracoding;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class OtpExtractor {
    public static void main(String[] args) {
        String smsNotification = "Jangan berikan kepada siapapun. Kode OTP verifikasi transaksi Anda adalah 849201. Berlaku 5 menit.";
        // Pola mencari 6 digit angka berurutan
        Pattern pattern = Pattern.compile("\\b(\\d{6})\\b");
        Matcher matcher = pattern.matcher(smsNotification);
        if (matcher.find()) {
            String extractedOtp = matcher.group(1);
            System.out.println("✅ Ekstraksi Berhasil! Kode OTP: " + extractedOtp);
        } else {
            System.out.println("❌ Gagal menemukan kode OTP.");
        }
    }
}
