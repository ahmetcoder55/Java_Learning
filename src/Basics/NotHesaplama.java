package Basics;

import java.util.Scanner;

public class NotHesaplama {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Vize notunuzu giriniz (0-100): ");
        double vize = scanner.nextDouble();

        System.out.print("Final notunuzu giriniz (0-100): ");
        double finalNotu = scanner.nextDouble();

        // Ortalama hesaplama (%40 Vize, %60 Final)
        double ortalama = (vize * 0.40) + (finalNotu * 0.60);

        System.out.println("\n--- SONUÇ ---");
        System.out.println("Dönem Ortalamanız: " + ortalama);

        // Geçme kalma kontrolü
        if (ortalama >= 50) {
            System.out.println("Durum: Geçtiniz! Tebrikler 🎉");
        } else {
            System.out.println("Durum: Maalesef dersten kaldınız.");
        }

        scanner.close();
    }
}