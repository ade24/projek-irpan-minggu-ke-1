package com.juaracoding;

import java.util.Scanner;

public class LoanCalculatorTest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input data dari terminal
        System.out.print("Masukkan Loan Application ID (contoh: LOAN-2026-001): ");
        String loanApplicationId = scanner.nextLine();

        System.out.print("Masukkan Nama Lengkap Nasabah: ");
        String borrowerName = scanner.nextLine();

        System.out.print("Masukkan Pokok Pinjaman (Rp): ");
        double principalAmount = scanner.nextDouble();

        System.out.print("Masukkan Jangka Waktu Pinjaman (bulan): ");
        int tenorMonths = scanner.nextInt();

        System.out.print("Masukkan Bunga Tahunan (%) : ");
        double annualInterestRate = scanner.nextDouble();

        System.out.print("Masukkan Biaya Provisi Administrasi (%) : ");
        double provisionFeePercent = scanner.nextDouble();

        // Hitung biaya provisi
        double provisionFeeAmount = principalAmount * (provisionFeePercent / 100.0);

        // Hitung dana bersih yang diterima
        double netAmountReceived = principalAmount - provisionFeeAmount;

        // Hitung bunga bulanan
        double monthlyInterestRate = annualInterestRate / 12.0;

        // Total bunga selama tenor
        double totalInterestAmount = principalAmount * (annualInterestRate / 100.0) * (tenorMonths / 12.0);

        // Total pengembalian pinjaman
        double totalRepaymentAmount = principalAmount + totalInterestAmount;

        // Cicilan per bulan
        double monthlyInstallment = totalRepaymentAmount / tenorMonths;

        // Validasi kelayakan pinjaman
        boolean isEligible = (principalAmount >= 1000000) && (principalAmount <= 50000000);

        // Output hasil
        System.out.println("\n==== Hasil Simulasi Pinjaman ====");
        System.out.println("Loan Application ID     : " + loanApplicationId);
        System.out.println("Nama Nasabah            : " + borrowerName);
        System.out.printf("Pokok Pinjaman          : Rp %.2f\n", principalAmount);
        System.out.println("Jangka Waktu (bulan)    : " + tenorMonths);
        System.out.printf("Bunga Tahunan           : %.2f %%\n", annualInterestRate);
        System.out.printf("Biaya Provisi           : Rp %.2f\n", provisionFeeAmount);
        System.out.printf("Dana Bersih Diterima    : Rp %.2f\n", netAmountReceived);
        System.out.printf("Bunga Bulanan           : %.2f %%\n", monthlyInterestRate);
        System.out.printf("Total Bunga Selama Tenor: Rp %.2f\n", totalInterestAmount);
        System.out.printf("Total Pengembalian      : Rp %.2f\n", totalRepaymentAmount);
        System.out.printf("Cicilan per Bulan       : Rp %.2f\n", monthlyInstallment);
        System.out.println("Status Kelayakan Pinjaman: " + (isEligible ? "Layak" : "Tidak Layak"));

        scanner.close();
    }
}
