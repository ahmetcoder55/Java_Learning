package Basics;

public class CharOrnegi {
    public static void main(String[] args) {
        // char: 16-bit, tek bir karakter saklar. Tek tırnak (' ') kullanılır.
        char harfNotu = 'A';
        char paraBirimi = '₺';
        char rakamKarakteri = '7'; // Bu bir sayı değil, '7' karakteridir.

        // Unicode veya ASCII kod üzerinden de tanımlanabilir
        char asciiA = 65; // ASCII tablosunda 65 'A' harfine karşılık gelir

        System.out.println("--- CHAR VERİ TİPİ ---");
        System.out.println("Harf Notu: " + harfNotu);
        System.out.println("Para Birimi: " + paraBirimi);
        System.out.println("Rakam Karakteri: " + rakamKarakteri);
        System.out.println("ASCII 65 Karşılığı: " + asciiA);
    }
}