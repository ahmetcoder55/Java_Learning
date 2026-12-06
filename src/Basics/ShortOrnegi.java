package Basics;
//Short
public class ShortOrnegi {
    public static void main(String[] args) {
        // short: 16-bit, -32,768 ile 32,767 arasında değer alır.
        short mahalleNufusu = 25000;
        short yil = 2026;

        System.out.println("--- SHORT VERİ TİPİ ---");
        System.out.println("Mahalle Nüfusu: " + mahalleNufusu);
        System.out.println("Yıl: " + yil);
        System.out.println("Short minimum değer: " + Short.MIN_VALUE);
        System.out.println("Short maksimum değer: " + Short.MAX_VALUE);
    }
}