package Basics;

import java.util.Scanner;

public class GenelTekrarUygulamasi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean sistemCalisiyor = true;

        System.out.println("=========================================");
        System.out.println("  JAVA TEMELLERİ KAPSAMLI UYGULAMA PANELİ  ");
        System.out.println("=========================================");

        while (sistemCalisiyor) {
            System.out.println("\nLütfen yapmak istediğiniz işlemi seçin:");
            System.out.println("1 - Not Ortalaması ve Geçme Durumu");
            System.out.println("2 - Yaş ve Ehliyet Kontrolü");
            System.out.println("3 - 1'den N'e Kadar Olan Sayıların Toplamı (For Döngüsü)");
            System.out.println("4 - Çıkış Yap");
            System.out.print("Seçiminiz (1-4): ");

            int secim = scanner.nextInt();

            switch (secim) {
                case 1:
                    // Not Hesaplama Modülü
                    System.out.print("Vize Notunu Giriniz: ");
                    double vize = scanner.nextDouble();
                    System.out.print("Final Notunu Giriniz: ");
                    double finalNotu = scanner.nextDouble();

                    double ortalama = (vize * 0.40) + (finalNotu * 0.60);
                    System.out.println("Dönem Ortalamanız: " + ortalama);

                    if (ortalama >= 50) {
                        System.out.println("Durum: Dersten Geçtiniz! ✅");
                    } else {
                        System.out.println("Durum: Maalesef Kaldınız. ❌");
                    }
                    break;

                case 2:
                    // Ehliyet Kontrol Modülü
                    System.out.print("Yaşınızı giriniz: ");
                    int yas = scanner.nextInt();

                    if (yas >= 18) {
                        System.out.println("Ehliyet alabilirsiniz! 🚗");
                    } else {
                        int kalanYil = 18 - yas;
                        System.out.println("Ehliyet almak için " + kalanYil + " yıl beklemelisiniz.");
                    }
                    break;

                case 3:
                    // Döngü Hesaplama Modülü
                    System.out.print("Kaça kadar olan sayıları toplayalım? (N): ");
                    int n = scanner.nextInt();
                    int toplam = 0;

                    for (int i = 1; i <= n; i++) {
                        toplam += i; // toplam = toplam + i
                    }
                    System.out.println("1'den " + n + "'e kadar olan sayıların toplamı: " + toplam);
                    break;

                case 4:
                    // Çıkış Modülü
                    sistemCalisiyor = false;
                    System.out.println("Programdan çıkılıyor. İyi çalışmalar! 👋");
                    break;

                default:
                    System.out.println("Geçersiz seçim! Lütfen 1 ile 4 arasında bir değer girin.");
            }
        }

        scanner.close();
    }
}