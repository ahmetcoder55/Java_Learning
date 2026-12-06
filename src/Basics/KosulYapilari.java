package Basics;

import java.util.Scanner;

public class KosulYapilari {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Lütfen yaşınızı giriniz: ");
        int yas = scanner.nextInt();

        // If-Else Karar Yapısı
        if (yas < 18) {
            System.out.println("Üzgünüm, ehliyet almak için yaşınız henüz tutmuyor.");
        } else if (yas >= 18 && yas < 65) {
            System.out.println("Tebrikler, ehliyet alabilirsiniz!");
        } else {
            System.out.println("Yaş sınırından dolayı özel sağlık raporu gerekebilir.");
        }

        scanner.close();
    }
}