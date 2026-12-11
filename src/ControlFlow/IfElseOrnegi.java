package ControlFlow;

import java.util.Scanner;

public class IfElseOrnegi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Sınav puanınızı girin (0-100): ");
        int puan = scanner.nextInt();

        // Önce geçerli aralık kontrolü
        if (puan < 0 || puan > 100) {
            System.out.println("Hata: Puan 0 ile 100 arasında olmalıdır.");
        } else if (puan >= 85) {
            System.out.println("Harf Notu: AA (Çok İyi)");
        } else if (puan >= 70) {
            System.out.println("Harf Notu: BB (İyi)");
        } else if (puan >= 50) {
            System.out.println("Harf Notu: CC (Geçer)");
        } else {
            System.out.println("Harf Notu: FF (Kaldı)");
        }

        // Tek satırlık kısa koşul (Ternary Operator): kosul ? dogruysa : yanlissa
        if (puan >= 0 && puan <= 100) {
            String durum = (puan >= 50) ? "Başarılı" : "Tekrar Denenmeli";
            System.out.println("Genel Durum: " + durum);
        }

        scanner.close();
    }
}