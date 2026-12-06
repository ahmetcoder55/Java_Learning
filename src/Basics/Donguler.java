package Basics;

public class Donguler {
    public static void main(String[] args) {
        // 1. For Döngüsü: Belirli bir aralıkta dönmek için
        System.out.println("--- 1'den 5'e Kadar Sayılar (For) ---");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Adım: " + i);
        }

        // 2. While Döngüsü: Belirli bir koşul sağlandığı sürece dönmek için
        System.out.println("\n--- Geri Sayım (While) ---");
        int sayac = 3;
        while (sayac > 0) {
            System.out.println("Kalan süre: " + sayac);
            sayac--; // Sayacı bir azaltıyoruz ki sonsuz döngüye girmesin!
        }
        System.out.println("Süre bitti!");
    }
}