package Basics;
//Byte
public class ByteOrnegi {
    public static void main(String[] args) {
        // byte: 8-bit, -128 ile 127 arasında değer alır.
        byte sicaklik = 24;
        byte ogrenciNotu = 100;

        System.out.println("--- BYTE VERİ TİPİ ---");
        System.out.println("Hava Sıcaklığı: " + sicaklik + " derece");
        System.out.println("Öğrenci Notu: " + ogrenciNotu);
        System.out.println("Byte minimum değer: " + Byte.MIN_VALUE);
        System.out.println("Byte maksimum değer: " + Byte.MAX_VALUE);
    }
}