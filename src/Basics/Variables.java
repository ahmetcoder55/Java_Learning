package Basics;
public class Variables {
    public static void main(String[] args) {
        // ==========================================
        // 1. İLKEL (PRİMİTİVE) VERİ TİPLERİ
        // ==========================================

        // --- TAM SAYILAR ---
        // byte: 8-bitlik veri saklar (-128 ile 127 arası)
        byte yas = 25;

        // short: 16-bitlik veri saklar (-32,768 ile 32,767 arası)
        short mahalleNufusu = 25000;

        // int: En yaygın kullanılan tam sayı tipidir (32-bit).
        int ogrenciSayisi = 1450;

        // long: Çok büyük tam sayılar için kullanılır (64-bit). 
        // Not: Sonuna büyük 'L' (veya küçük 'l') harfi koyulması zorunludur.
        long dunyadakiNufus = 8000000000L;

        // --- ONDALIKLI SAYILAR ---
        // float: Küçük ondalıklı sayılar içindir (32-bit). 
        // Not: Sonuna mutlaka 'f' veya 'F' harfi konulmalıdır.
        float urunFiyati = 49.99f;

        // double: Varsayılan ondalıklı sayı tipidir (64-bit). Daha hassas hesaplamalar için kullanılır.
        double piSayisi = 3.1415926535;

        // --- KARAKTER VE MANTIKSAL ---
        // char: Tek bir karakter saklar. Tek tırnak (' ') içine yazılır.
        char cinsiyet = 'E';

        // boolean: Sadece iki değer alabilir: true (doğru) veya false (yanlış).
        boolean javaEgleniyorMu = true;

        // ==========================================
        // 2. REFERANS VERİ TİPİ (İSTİSNAİ VE EN ÖNEMLİSİ)
        // ==========================================
        // String: Metinleri saklamak için kullanılan bir sınıftır (class). 
        // İlkel değil, referans tiplidir ve çift tırnak (" ") ile kullanılır.
        String ogrenciAdi = "Ahmet Yılmaz";

        // ==========================================
        // 3. EKRANA YAZDIRMA (ÇIKTI ALMA)
        // ==========================================
        System.out.println("--- DEĞİŞKENLER ÖRNEK ÇIKTILARI ---");
        System.out.println("Öğrenci Adı: " + ogrenciAdi);
        System.out.println("Yaş: " + yas);
        System.out.println("Öğrenci Sayısı: "+ ogrenciSayisi);
        System.out.println("Ürün Fiyatı: " + urunFiyati + " TL");
        System.out.println("Pi Sayısı: " + piSayisi);
        System.out.println("Cinsiyet: " + cinsiyet);
        System.out.println("Java Eğlenceli mi?: " + javaEgleniyorMu);
    }
}