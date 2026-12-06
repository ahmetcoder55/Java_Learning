package Basics;

public class FloatOrnegi {
    public static void main(String[] args) {
        // float: 32-bit, ondalıklı sayılar. Sonuna 'f' harfi konulmalıdır.
        float sicaklikOndalikli = 23.5f;
        float urunKdvOrani = 0.18f;
        float piSayisi=3.14f;



        System.out.println("--- FLOAT VERİ TİPİ ---");
        System.out.println("Hava Sıcaklığı: " + sicaklikOndalikli);
        System.out.println("KDV Oranı: " + urunKdvOrani);
        System.out.println("Float minimum değer: " + Float.MIN_VALUE);
        System.out.println("Float maksimum değer: " + Float.MAX_VALUE);

        System.out.println("Pi Sayısı:"+piSayisi);
    }
}