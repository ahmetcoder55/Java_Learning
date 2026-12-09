package Basics;

import java.util.Scanner;

public class ScannerExample {
    public static void main(String[] args) {
        // Klavyeden veri okumak için Scanner nesnesi oluşturulur
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- KULLANICI BİLGİ FORMU ---");

        // 1. Metin (String) alma
        System.out.print("Adınız: ");
        String ad = scanner.nextLine();

        // 2. Tam sayı (int) alma
        System.out.print("Yaşınız: ");
        int yas = scanner.nextInt();

        // 3. Ondalıklı sayı (double) alma
        System.out.print("Boyunuz (örnek 1,78 veya 1.78): ");
        double boy = scanner.nextDouble();

        // Önemli not: nextInt() veya nextDouble() sonrası satır sonu (\n) karakteri kalabilir.
        // Ardından tekrar nextLine() kullanacaksan önce bir scanner.nextLine() çağırarak tamponu temizlemelisin.
        scanner.nextLine();

        System.out.print("En sevdiğin programlama dili: ");
        String favoriDil = scanner.nextLine();

        System.out.println("\n--- GİRİLEN BİLGİLER ---");
        System.out.println("Ad: " + ad);
        System.out.println("Yaş: " + yas);
        System.out.println("Boy: " + boy + " m");
        System.out.println("Favori Dil: " + favoriDil);

        // Kaynak sızıntısını önlemek için Scanner kapatılır
        scanner.close();
    }
}