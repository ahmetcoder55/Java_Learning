package ControlFlow;

import java.util.Scanner;

public class KontrolUygulamasi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double bakiye = 1000.0;
        boolean devam = true;

        System.out.println("=== MINI BAKIYE KONTROL UYGULAMASI ===");

        while (devam) {
            System.out.println("\nMevcut Bakiye: " + bakiye + " TL");
            System.out.println("1 - Para Yatır");
            System.out.println("2 - Para Çek");
            System.out.println("3 - Çıkış");
            System.out.print("Seçiminiz: ");

            int secim = scanner.nextInt();

            switch (secim) {
                case 1:
                    System.out.print("Yatırılacak tutar: ");
                    double yatirilan = scanner.nextDouble();
                    if (yatirilan > 0) {
                        bakiye += yatirilan;
                        System.out.println("İşlem tamamlandı. Yeni bakiye: " + bakiye + " TL");
                    } else {
                        System.out.println("Geçersiz tutar! Pozitif bir değer girin.");
                    }
                    break;

                case 2:
                    System.out.print("Çekilecek tutar: ");
                    double cekilen = scanner.nextDouble();
                    if (cekilen <= 0) {
                        System.out.println("Geçersiz tutar!");
                    } else if (cekilen > bakiye) {
                        System.out.println("Yetersiz bakiye!");
                    } else {
                        bakiye -= cekilen;
                        System.out.println("Lütfen paranızı alın. Kalan bakiye: " + bakiye + " TL");
                    }
                    break;

                case 3:
                    devam = false;
                    System.out.println("Uygulamadan çıkılıyor. Görüşmek üzere!");
                    break;

                default:
                    System.out.println("Lütfen 1, 2 veya 3 seçin.");
            }
        }

        scanner.close();
    }
}