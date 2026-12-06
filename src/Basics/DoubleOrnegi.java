package Basics;

public class DoubleOrnegi {
    public static void main(String[] args) {
        // double: 64-bit, Java'nın varsayılan ondalıklı sayı tipidir.
        double piSayisi = 3.141592653535;
        double bitcoinFiyati = 94500.75;

        System.out.println("--- DOUBLE VERİ TİPİ ---");
        System.out.println("Pi Sayısı: " + piSayisi);
        System.out.println("Bitcoin Fiyatı: $" + bitcoinFiyati);
        System.out.println("Double minimum değer: " + Double.MIN_VALUE);
        System.out.println("Double maksimum değer: " + Double.MAX_VALUE);
    }
}