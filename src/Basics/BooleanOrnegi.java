package Basics;

public class BooleanOrnegi {
    public static void main(String[] args) {
        // boolean: Yalnızca true veya false değerini alır.
        boolean javaOgreniyorMuyum = true;
        boolean projeyiBitirdikMi = false;

        int yas = 19;
        boolean resitMi = yas >= 18; // Karşılaştırma sonucu true döner

        System.out.println("--- BOOLEAN VERİ TİPİ ---");
        System.out.println("Java öğreniyor muyum?: " + javaOgreniyorMuyum);
        System.out.println("Projeyi bitirdik mi?: " + projeyiBitirdikMi);
        System.out.println("Yaş 18 veya üzeri mi?: " + resitMi);
    }
}