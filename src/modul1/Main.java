package modul1;
/*
class Codelab1{
    public static void main(String[] args) {
        String[] nama = {"Abi", "Arsya", "Mori", "Saechi", "Fredrinn", "Fredrina", "fredini"};
        String namaTerpanjang = cariNamaTerpanjang(nama);
        System.out.println("Nama terpanjang adalah: " + namaTerpanjang);
    }

    public static String cariNamaTerpanjang(String[] daftarNama) {
        String namaMax = daftarNama[0];
        for (String nama : daftarNama) {
            if (nama.length() > namaMax.length()) {
                namaMax = nama;
            }
        }
        return namaMax;
    }
}
*/

import java.util.Scanner;

// 1. Buat custom exception
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class AgeValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan usia Anda: ");

        try {
            int usia = scanner.nextInt(); // baca input user

            // 2. Validasi usia
            if (usia <= 0 || usia >= 120) {
                throw new InvalidAgeException("Usia harus lebih besar dari 0 dan kurang dari 120!");
            }

            System.out.println("Usia Anda valid: " + usia);

        } catch (InvalidAgeException e) {
            // 3. Tangkap exception custom
            System.out.println("Terjadi error: " + e.getMessage());
        } catch (Exception e) {
            // Tangkap error lain misal input bukan angka
            System.out.println("Input tidak valid!");
        }

        scanner.close();
    }
}

