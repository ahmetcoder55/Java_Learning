package ControlFlow;

import java.util.Scanner;

public class WhileDongusuOrnegi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. while döngüsü: Koşul baştan kontrol edilir
        System.out.println("=== GERİ SAYIM (while) ===");
        int kalan = 5;
        while (kalan > 0) {
            System.out.println("Kalan saniye: " + kalan);
            kalan--; // Sayacı azaltmazsak sonsuz döngü oluşur
        }

        // 2. do-while döngüsü: Önce bir kez çalışır, sonra koşula bakar
        System.out.println("\n=== DO-WHILE ÖRNEĞİ ===");
        int sifre;
        int dogruSifre = 1234;
        do {
            System.out.print("4 haneli şifreyi girin (ipucu: 1234): ");
            sifre = scanner.nextInt();

            if (sifre != dogruSifre) {
                System.out.println("Hatalı şifre, tekrar deneyin.");
            }
        } while (sifre != dogruSifre);

        System.out.println("Giriş başarılı!");
        scanner.close();
    }
}