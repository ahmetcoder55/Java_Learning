package Basics;

public class StringOrnegi {
    public static void main(String[] args) {
        // String: Referans veri tipidir (sınıf), çift tırnak (" ") ile tanımlanır.
        String ad = "Emre";
        String soyad = "Kaya";
        String tamAd = ad + " " + soyad;

        System.out.println("--- STRİNG VERİ TİPİ ---");
        System.out.println("Tam Ad: " + tamAd);
        System.out.println("Karakter Uzunluğu: " + tamAd.length());
        System.out.println("Büyük Harf: " + tamAd.toUpperCase());
        System.out.println("Küçük Harf: " + tamAd.toLowerCase());
        System.out.println("'Emre' içeriyor mu?: " + tamAd.contains("Emre"));
    }
}