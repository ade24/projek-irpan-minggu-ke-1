package com.juaracoding;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class CartMatrixValidator2 {

    private static final int COL_NAMA = 0;
    private static final int COL_HARGA = 1;
    private static final int COL_KUANTITAS = 2;
    private static final int COL_STOK = 3;

    public static void main(String[] args) {
        String[][] dataBarang = {
                { "Laptop Asus SDET", "14500000", "1", "true" },
                { "Mechanical Keyboard", "850000", "2", "true" },
                { "Mouse Wireless", "250000", "2", "true" },
                { "USB-C Hub", "350000", "1", "false" },
                { "Monitor 24 Inch", "2100000", "1", "true" }
        };

        long totalBelanja = 0L;
        long hargaTermahal = -1L;
        String barangTermahal = "-";
        int itemTerproses = 0;

        System.out.println("============================================================");
        System.out.println("      STRUK RINCIAN & VALIDASI KERANJANG (DATA-DRIVEN)      ");
        System.out.println("============================================================");

        for (int i = 0; i < dataBarang.length; i++) {
            String nama = dataBarang[i][COL_NAMA];
            long harga = Long.parseLong(dataBarang[i][COL_HARGA]);
            int kuantitas = Integer.parseInt(dataBarang[i][COL_KUANTITAS]);
            boolean tersedia = Boolean.parseBoolean(dataBarang[i][COL_STOK]);

            long subtotal = harga * kuantitas;

            if (!tersedia) {
                System.out.println("Warning: " + nama + " Stok Kosong!");
                continue;
            }

            totalBelanja += subtotal;
            itemTerproses++;

            if (harga > hargaTermahal) {
                hargaTermahal = harga;
                barangTermahal = nama;
            }

            System.out.printf("%-22s | %2d x %-13s = %s%n",
                    nama,
                    kuantitas,
                    formatRupiah(harga),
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
