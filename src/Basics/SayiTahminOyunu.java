package Basics;

import java.util.Scanner;

public class SayiTahminOyunu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int hedefSayi = 42; // Bilgisayarın tuttuğunu varsaydığımız sayı
        int tahmin = 0;
        int denemeSayisi = 0;

        System.out.println("--- SAYI TAHMİN OYUNU ---");
        System.out.println("1 ile 100 arasında bir sayı tuttum. Bakalım bulabilecek misin?");

        // Kullanıcı doğru tahmin edene kadar döngü çalışmaya devam eder
        while (tahmin != hedefSayi) {
            System.out.print("Tahmininiz: ");
            tahmin = scanner.nextInt();
            denemeSayisi++;

            if (tahmin < hedefSayi) {
                System.out.println("Daha BÜYÜK bir sayı söyleyin 📈");
            } else if (tahmin > hedefSayi) {
                System.out.println("Daha KÜÇÜK bir sayı söyleyin 📉");
            } else {
                System.out.println("\nTebrikler! 🎉 " + denemeSayisi + ". denemede doğru tahmin ettin.");
            }
        }

        scanner.close();
    }
}