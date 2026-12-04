package com.juaracoding;

import java.util.Scanner;

public class ScholarshipEvaluatorTest {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Deklarasi variabel
        String applicantId;
        String applicantName;
        String educationLevel;
        double logicScore;
        double codingScore;
        boolean hasCompletedDocuments;
        int yearsOfExperience;

        double finalScore;
        String grade;
        String scholarshipStatus;
        String testingStatus;

        // Input data pendaftar
        System.out.println("==========================================");
        System.out.println(" JUARACODING ACADEMY");
        System.out.println(" SCHOLARSHIP QUALIFICATION ENGINE");
        System.out.println("==========================================");

        System.out.print("Masukkan ID Pendaftar       : ");
        applicantId = input.nextLine();

        System.out.print("Masukkan Nama Lengkap       : ");
        applicantName = input.nextLine();

        System.out.print("Jenjang Pendidikan (SMK/D3/S1/S2): ");
        educationLevel = input.nextLine();

        System.out.print("Masukkan Skor Tes Logika    : ");
        logicScore = input.nextDouble();

        System.out.print("Masukkan Skor Tes Coding    : ");
        codingScore = input.nextDouble();

        System.out.print("Dokumen Lengkap (true/false): ");
        hasCompletedDocuments = input.nextBoolean();

        System.out.print("Pengalaman Kerja (tahun)    : ");
        yearsOfExperience = input.nextInt();

        // Validasi input
        if (logicScore < 0 || logicScore > 100 ||
                codingScore < 0 || codingScore > 100 ||
                yearsOfExperience < 0) {

            System.out.println("\nInput tidak valid!");
            System.out.println("Skor harus 0-100 dan pengalaman tidak boleh negatif.");

        } else {

            // Menghitung skor rata-rata akhir
            finalScore = (logicScore * 0.40) +
                    (codingScore * 0.60);

            // Menentukan grade menggunakan if-else
            if (finalScore >= 85.0) {
                grade = "A (EXCELLENT)";
            } else if (finalScore >= 75.0) {
                grade = "B (GOOD)";
            } else if (finalScore >= 65.0) {
                grade = "C (SATISFACTORY)";
            } else {
                grade = "D (UNQUALIFIED)";
            }

            // Menentukan status beasiswa menggunakan Nested If
            if (hasCompletedDocuments == false) {

                scholarshipStatus = "REJECTED (Dokumen Administrasi Tidak Lengkap)";

            } else {

                if (finalScore >= 85.0) {

                    scholarshipStatus = "FULL_SCHOLARSHIP_100% (Beasiswa Penuh Bebas Biaya)";

                } else {

                    if (finalScore >= 75.0) {

                        if (yearsOfExperience == 1) {

                            scholarshipStatus = "PARTIAL_SCHOLARSHIP_75%";

                        } else if (yearsOfExperience == 0) {

                            scholarshipStatus = "PARTIAL_SCHOLARSHIP_50%";

                        } else {

                            scholarshipStatus = "REGULAR_ADMISSION (Tidak Mendapatkan Beasiswa)";
                        }

                    } else {

                        scholarshipStatus = "REGULAR_ADMISSION (Tidak Mendapatkan Beasiswa)";
                    }
                }
            }

            // Menentukan status pengujian
            if (scholarshipStatus.equals(
                    "FULL_SCHOLARSHIP_100% (Beasiswa Penuh Bebas Biaya)") ||
                    scholarshipStatus.equals("PARTIAL_SCHOLARSHIP_75%") ||
                    scholarshipStatus.equals("PARTIAL_SCHOLARSHIP_50%")) {

                testingStatus = "PASS (QUALIFIED)";

            } else {

                testingStatus = "FAIL (NOT QUALIFIED)";
            }

            // Menampilkan hasil evaluasi
            System.out.println("\n==========================================");
            System.out.println("       HASIL EVALUASI BEASISWA");
            System.out.println("==========================================");

            System.out.println("ID Pendaftar       : " + applicantId);
            System.out.println("Nama Lengkap       : " + applicantName);
            System.out.println("Pendidikan         : " + educationLevel);
            System.out.println("Pengalaman Kerja   : " + yearsOfExperience + " tahun");
            System.out.println("Dokumen Lengkap    : " + hasCompletedDocuments);

            System.out.println("------------------------------------------");
            System.out.println("Skor Tes Logika    : " + logicScore + " (Bobot 40%)");
            System.out.println("Skor Tes Coding    : " + codingScore + " (Bobot 60%)");
            System.out.printf("Skor Akhir         : %.2f%n", finalScore);
            System.out.println("Grade              : " + grade);

            System.out.println("------------------------------------------");
            System.out.println("Hasil Kelayakan    : " + scholarshipStatus);
            System.out.println("Status Pengujian   : " + testingStatus);

            System.out.println("==========================================");
        }

        input.close();
    }
}
