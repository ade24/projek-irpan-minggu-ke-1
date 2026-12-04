package com.juaracoding;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class CartMatrixValidator {

    public static void main(String[] args) {
        String[] namaBarang = {
                "Laptop Asus SDET",
                "Mechanical Keyboard",
                "Mouse Wireless",
                "USB-C Hub",
                "Monitor 24 Inch"
        };
        long[] hargaSatuan = { 14500000L, 850000L, 250000L, 350000L, 2100000L };
        int[] kuantitasBeli = { 1, 2, 2, 1, 1 };
        boolean[] statusStok = { true, true, true, false, true };

        long totalBelanja = 0L;
        long hargaTermahal = -1L;
        String barangTermahal = "-";
        int itemTerproses = 0;

        System.out.println("============================================================");
        System.out.println("           STRUK RINCIAN & VALIDASI KERANJANG BELANJA       ");
        System.out.println("============================================================");

        for (int i = 0; i < namaBarang.length; i++) {
            long subtotal = hargaSatuan[i] * kuantitasBeli[i];

            if (!statusStok[i]) {
                System.out.println("Warning: " + namaBarang[i] + " Stok Kosong!");
                continue;
            }

            totalBelanja += subtotal;
            itemTerproses++;

            if (hargaSatuan[i] > hargaTermahal) {
                hargaTermahal = hargaSatuan[i];
                barangTermahal = namaBarang[i];
            }

            System.out.printf("%-22s | %2d x %-13s = %s%n",
                    namaBarang[i],
                    kuantitasBeli[i],
                    formatRupiah(hargaSatuan[i]),
                    formatRupiah(subtotal));
        }

        long nominalDiskon = hitungDiskon(totalBelanja);
        long totalBayarAkhir = totalBelanja - nominalDiskon;

        System.out.println("------------------------------------------------------------");
        System.out.printf("%-38s : %s%n", "Total Belanja Bersih (In-Stock)", formatRupiah(totalBelanja));
        System.out.printf("%-38s : -%s%n", "Diskon Voucher", formatRupiah(nominalDiskon));
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-38s : %s%n", "Total Bayar Akhir", formatRupiah(totalBayarAkhir));

        if (itemTerproses > 0) {
            System.out.printf("%-38s : %s (%s)%n",
                    "Barang Paling Mahal (Dibeli)",
                    barangTermahal,
                    formatRupiah(hargaTermahal));
        } else {
            System.out.printf("%-38s : Tidak ada barang tersedia%n", "Barang Paling Mahal (Dibeli)");
        }
        System.out.println("============================================================");
    }

    private static long hitungDiskon(long totalBelanja) {
        final long BATAS_DISKON_10 = 10_000_000L;
        final long BATAS_DISKON_5 = 5_000_000L;
        final long MAKS_DISKON = 1_500_000L;

        if (totalBelanja >= BATAS_DISKON_10) {
            long diskon = (totalBelanja * 10L) / 100L;
            return Math.min(diskon, MAKS_DISKON);
        } else if (totalBelanja >= BATAS_DISKON_5) {
            return (totalBelanja * 5L) / 100L;
        }
        return 0L;
    }

    private static String formatRupiah(long amount) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator('.');
        symbols.setMonetaryDecimalSeparator(',');

        DecimalFormat formatter = new DecimalFormat("#,##0", symbols);
        return "Rp " + formatter.format(amount);
    }
}