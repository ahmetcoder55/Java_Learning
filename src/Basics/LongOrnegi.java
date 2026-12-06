package Basics;
//Long
public class LongOrnegi {
    public static void main(String[] args) {
        // long: 64-bit, çok büyük tam sayılar için kullanılır. Sonuna 'L' konulur.
        long dunyadakiNufus = 8000000000L;
        long isikYiliMesafesi = 9460730472580800L; // Kilometre cinsinden yaklaşık

        System.out.println("--- LONG VERİ TİPİ ---");
        System.out.println("Dünya Nüfusu: " + dunyadakiNufus);
        System.out.println("Işık Yılı Mesafesi: " + isikYiliMesafesi + " km");
        System.out.println("Long minimum değer: " + Long.MIN_VALUE);
        System.out.println("Long maksimum değer: " + Long.MAX_VALUE);
    }
}
//Long Örneği