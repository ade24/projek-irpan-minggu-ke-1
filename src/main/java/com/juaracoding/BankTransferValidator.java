package com.juaracoding;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.text.NumberFormat;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BankTransferValidator {

    public static void main(String[] args) {

        // 1. Dataset transaksi perbankan
        String[] rawTransfers = {
                "TRX: FT20261008-882190 | Waktu: 2026-10-08 09:15:30 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BCA-8830192841 (Siti Rahma) | Nominal: Rp 2.500.000,00 | Tipe: BI-FAST | Status: SUCCESS",

                "TRX: FT20261008-882191 | Waktu: 2026-10-08 11:20:10 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: MANDIRI-1200098124 (Toko Komputer) | Nominal: Rp 14.750.000,00 | Tipe: REALTIME_ONLINE | Status: SUCCESS",

                "TRX: FT20261008-882192 | Waktu: 2026-10-08 14:45:00 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BRI-0209182391 (Andi Wijaya) | Nominal: Rp 500.000,00 | Tipe: BI-FAST | Status: SUCCESS",

                "TRX: FT20261008-882193 | Waktu: 2026-10-08 20:10:45 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BNI-9910293841 (Rina Amelia) | Nominal: Rp 50.000.000,00 | Tipe: RTGS | Status: SUCCESS"
        };

        // 2. Membuat pola Regex
        String regex = "TRX:\\s*(FT\\d{8}-\\d{6})\\s*\\|\\s*" +
                "Waktu:\\s*(\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2})\\s*\\|\\s*" +
                "Rek Asal:.*?\\|\\s*" +
                "Rek Tujuan:\\s*([A-Z]+-?\\d+)\\s*\\(([^)]+)\\)\\s*\\|\\s*" +
                "Nominal:\\s*(Rp\\s*[\\d.]+,\\d{2})\\s*\\|\\s*" +
                "Tipe:\\s*(BI-FAST|REALTIME_ONLINE|RTGS)\\s*\\|\\s*" +
                "Status:\\s*(\\w+)";

        Pattern pattern = Pattern.compile(regex);

        // 3. Format tanggal dan waktu
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // 4. Format angka rupiah
        NumberFormat rupiah = NumberFormat.getNumberInstance(Locale.of("id", "ID"));

        rupiah.setMinimumFractionDigits(2);
        rupiah.setMaximumFractionDigits(2);

        // 5. Variabel rekapitulasi
        double totalTransfer = 0;
        double totalAdmin = 0;
        double grandTotalDebit = 0;

        System.out.println("==============================================================");
        System.out.println("          BANK TRANSFER STATEMENT & FEE AUDIT");
        System.out.println("==============================================================");

        System.out.printf(
                "%-20s %-18s %-18s %-12s %-12s %-25s%n",
                "Kode Transaksi",
                "Rek Tujuan",
                "Nama Penerima",
                "Nominal",
                "Admin",
                "Status Kliring");

        System.out.println(
                "------------------------------------------------------------------------------------------------");

        // 6. Looping untuk memproses seluruh transaksi
        for (String data : rawTransfers) {

            Matcher matcher = pattern.matcher(data);

            if (matcher.find()) {

                // Ekstraksi data menggunakan Regex
                String kodeTransaksi = matcher.group(1);
                String timestamp = matcher.group(2);
                String rekeningTujuan = matcher.group(3);
                String namaPenerima = matcher.group(4);
                String nominalString = matcher.group(5);
                String tipeTransfer = matcher.group(6);
                String status = matcher.group(7);

                // 7. Parsing nominal uang
                String nominalClean = nominalString
                        .replace("Rp", "")
                        .replace(".", "")
                        .replace(" ", "")
                        .replace(",", ".");

                double nominalTransfer = Double.parseDouble(nominalClean);

                // 8. Menghitung biaya admin
                double biayaAdmin = 0;

                switch (tipeTransfer) {

                    case "BI-FAST":
                        biayaAdmin = 2500;
                        break;

                    case "REALTIME_ONLINE":
                        biayaAdmin = 6500;
                        break;

                    case "RTGS":
                        biayaAdmin = 30000;
                        break;
                }

                // 9. Menghitung total debit
                double totalDebit = nominalTransfer + biayaAdmin;

                // 10. Parsing tanggal dan waktu
                LocalDateTime waktuTransaksi = LocalDateTime.parse(timestamp, formatter);

                LocalTime jamTransaksi = waktuTransaksi.toLocalTime();

                // 11. Validasi cut-off RTGS
                String statusKliring = "NOT_APPLICABLE";

                if (tipeTransfer.equals("RTGS")) {

                    LocalTime cutOff = LocalTime.of(15, 0, 0);

                    if (jamTransaksi.isAfter(cutOff)) {
                        statusKliring = "PENDING_NEXT_DAY_SETTLEMENT";
                    } else {
                        statusKliring = "SAME_DAY_SETTLED";
                    }
                }

                // 12. Akumulasi total transaksi
                totalTransfer += nominalTransfer;
                totalAdmin += biayaAdmin;
                grandTotalDebit += totalDebit;

                // 13. Menampilkan hasil audit
                System.out.printf(
                        "%-20s %-18s %-18s %-12s %-12s %-25s%n",
                        kodeTransaksi,
                        rekeningTujuan,
                        namaPenerima,
                        rupiah.format(nominalTransfer),
                        rupiah.format(biayaAdmin),
                        statusKliring);

                System.out.println(
                        "   Waktu: " + timestamp +
                                " | Tipe: " + tipeTransfer +
                                " | Status: " + status);

                System.out.println(
                        "   Total Debit: Rp " +
                                rupiah.format(totalDebit));

                System.out.println(
                        "------------------------------------------------------------------------------------------------");
            }
        }

        // 14. Menampilkan rekapitulasi
        System.out.println();
        System.out.println("============== REKAPITULASI LAPORAN QA ==============");

        System.out.println(
                "Total Transfer Bersih       : Rp " +
                        rupiah.format(totalTransfer));

        System.out.println(
                "Total Biaya Admin Perbankan : Rp " +
                        rupiah.format(totalAdmin));

        System.out.println(
                "Total Pengurangan Saldo     : Rp " +
                        rupiah.format(grandTotalDebit));

        System.out.println("=====================================================");
        System.out.println("              AUDIT SELESAI");
        System.out.println("=====================================================");
    }
}
