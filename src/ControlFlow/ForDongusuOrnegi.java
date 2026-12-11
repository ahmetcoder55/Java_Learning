package ControlFlow;

public class ForDongusuOrnegi {
    public static void main(String[] args) {
        System.out.println("=== 1'DEN 10'A ÇİFT SAYILAR (continue ile) ===");
        for (int i = 1; i <= 10; i++) {
            // Tek sayılarda bu adımı atla, sonraki tura geç
            if (i % 2 != 0) {
                continue;
            }
            System.out.print(i + " ");
        }

        System.out.println("\n\n=== İLK 5'E BÖLÜNEN SAYIDA DURMA (break ile) ===");
        for (int i = 1; i <= 20; i++) {
            if (i % 5 == 0) {
                System.out.println("İlk kat bulundu: " + i + " — döngü sonlandırılıyor.");
                break; // Döngüden tamamen çıkar
            }
            System.out.println("Kontrol edilen sayı: " + i);
        }

        System.out.println("\n=== BASİT ÇARPIM TABLOSU (İç İçe For) ===");
        for (int satir = 1; satir <= 3; satir++) {
            for (int sutun = 1; sutun <= 3; sutun++) {
                System.out.print(satir + "x" + sutun + "=" + (satir * sutun) + "\t");
            }
            System.out.println(); // Her satır sonunda alt satıra geç
        }
    }
}