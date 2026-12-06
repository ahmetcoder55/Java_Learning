package Basics;
//Int
public class IntOrnegi {
    public static void main(String[] args) {
        // int: 32-bit, en yaygın kullanılan tam sayı tipidir.
        int urunFiyati = 1250;
        int takipciSayisi = 150000;

        System.out.println("--- INT VERİ TİPİ ---");
        System.out.println("Ürün Fiyatı: " + urunFiyati + " TL");
        System.out.println("Takipçi Sayısı: " + takipciSayisi);
        System.out.println("Int minimum değer: " + Integer.MIN_VALUE);
        System.out.println("Int maksimum değer: " + Integer.MAX_VALUE);
    }
}