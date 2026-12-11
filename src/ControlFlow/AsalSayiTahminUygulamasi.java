package ControlFlow;

import java.util.Scanner;

public class AsalSayiTahminUygulamasi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ASAL SAYI TAHMİN VE KONTROL UYGULAMASI ===");
        System.out.print("İncelemek için bir tam sayı girin (ör. 17): ");
        int sayi = scanner.nextInt();

        System.out.print("Sizce bu sayı ASAL mı? (true / false): ");
        boolean kullaniciTahmini = scanner.nextBoolean();

        // Asal sayı kontrolü (1 ve 1'den küçük sayılar asal değildir)
        boolean gercektenAsalMi = true;
        if (sayi <= 1) {
            gercektenAsalMi = false;
        } else {
            int bolen = 2;
            while (bolen * bolen <= sayi) {
                if (sayi % bolen == 0) {
                    gercektenAsalMi = false;
                    break; // Bir bölen bulmak asal olmadığını kanıtlamak için yeterlidir
                }
                bolen++;
            }
        }

        System.out.println("\n--- SONUÇ ---");
        if (gercektenAsalMi) {
            System.out.println(sayi + " bir ASAL sayıdır.");
        } else {
            System.out.println(sayi + " asal sayı DEĞİLDİR.");
        }

        if (kullaniciTahmini == gercektenAsalMi) {
            System.out.println("Tahminin DOĞRU çıktı! Harika iş.");
        } else {
            System.out.println("Bu sefer tahminin tutmadı, bir sonraki sayıda tekrar dene!");
        }

        scanner.close();
    }
}