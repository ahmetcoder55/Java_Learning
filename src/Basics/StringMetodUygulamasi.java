package Basics;

import java.util.Scanner;

public class StringMetodUygulamasi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KULLANICI PROFİL DÜZENLEYİCİ ===");

        System.out.print("Adınızı ve soyadınızı girin: ");
        String hamAdSoyad = scanner.nextLine();

        System.out.print("E-posta adresinizi girin: ");
        String hamEposta = scanner.nextLine();

        // 1. trim(): Baş ve sondaki gereksiz boşlukları siler
        // 2. toLowerCase(): E-postayı standart küçük harfe çevirir
        String temizAdSoyad = hamAdSoyad.trim();
        String duzenliEposta = hamEposta.trim().toLowerCase();

        // 3. isBlank(): Kullanıcı boşluktan başka bir şey girmediyse uyarır
        if (temizAdSoyad.isBlank() || duzenliEposta.isBlank()) {
            System.out.println("\nHata: Ad soyad veya e-posta alanı boş bırakılamaz!");
            scanner.close();
            return;
        }

        // 4. contains(): E-posta formatında '@' işareti var mı kontrol eder
        boolean gecerliEposta = duzenliEposta.contains("@") && duzenliEposta.contains(".");

        // 5. indexOf() ve substring(): E-postadaki '@' işaretinden önceki kısmı (kullanıcı adı) alır
        String kullaniciAdi = "belirsiz";
        if (duzenliEposta.contains("@")) {
            int etKonumu = duzenliEposta.indexOf("@");
            kullaniciAdi = duzenliEposta.substring(0, etKonumu);
        }

        // 6. charAt() ve toUpperCase(): İsmin ilk baş harfini büyük alır
        char ilkHarf = Character.toUpperCase(temizAdSoyad.charAt(0));

        // 7. replace(): Metin içindeki belirli bir ifadeyi değiştirir
        String gizliEposta = duzenliEposta.replace(kullaniciAdi, "***");

        // 8. length(): Temiz ad-soyadın karakter uzunluğunu ölçer
        int karakterSayisi = temizAdSoyad.length();

        System.out.println("\n=== DÜZENLENMİŞ PROFİL ÖZETİ ===");
        System.out.println("Temiz Ad Soyad   : " + temizAdSoyad);
        System.out.println("Baş Harfi          : " + ilkHarf);
        System.out.println("Karakter Uzunluğu  : " + karakterSayisi);
        System.out.println("Kullanıcı Adı      : " + kullaniciAdi);
        System.out.println("Düzenli E-posta    : " + duzenliEposta);
        System.out.println("Gizlenmiş E-posta   : " + gizliEposta);
        System.out.println("E-posta Geçerli mi?: " + (gecerliEposta ? "Evet" : "Eksik/Hatalı görünüyor"));

        scanner.close();
    }
}