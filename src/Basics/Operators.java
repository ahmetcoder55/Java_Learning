package Basics;
public class Operators {
    public static void main(String[] args) {
        // ==========================================
        // 1. ARİTMETİK OPERATÖRLER (+, -, *, /, %)
        // ==========================================
        int sayi1 = 20;
        int sayi2 = 6;

        System.out.println("--- ARİTMETİK İŞLEMLER ---");
        System.out.println("Toplam: " + (sayi1 + sayi2));       // 26
        System.out.println("Fark: " + (sayi1 - sayi2));         // 14
        System.out.println("Çarpım: " + (sayi1 * sayi2));       // 120
        System.out.println("Bölüm: " + (sayi1 / sayi2));        // 3 (Tam sayı bölmesi)
        System.out.println("Mod (Kalan): " + (sayi1 % sayi2));  // 2 (20'nin 6'ya bölümünden kalan)

        // ==========================================
        // 2. ATAMA VE BİLEŞİK ATAMA OPERATÖRLERİ
        // ==========================================
        int x = 10;
        x += 5; // x = x + 5 demek (Yeni x: 15)
        System.out.println("\n--- ATAMA İŞLEMLERİ ---");
        System.out.println("x'in güncel hali (+=5): " + x);

        // ==========================================
        // 3. ARTTIRMA VE AZALTMA OPERATÖRLERİ (++, --)
        // ==========================================
        int p = 5;
        p++; // p'yi 1 arttırır (p artık 6 olur)
        System.out.println("\n--- ARTTIRMA / AZALTMA ---");
        System.out.println("p değeri (++ sonrası): " + p);

        // ==========================================
        // 4. KARŞILAŞTIRMA OPERATÖRLERİ (==, !=, >, <, >=, <=)
        // Sonuç her zaman boolean (true veya false) döner.
        // ==========================================
        int a = 15;
        int b = 20;

        System.out.println("\n--- KARŞILAŞTIRMA İŞLEMLERİ ---");
        System.out.println("a, b'ye eşit mi? " + (a == b));      // false
        System.out.println("a, b'den farklı mı? " + (a != b));   // true
        System.out.println("a, b'den küçük mü? " + (a < b));     // true

        // ==========================================
        // 5. MANTISAL OPERATÖRLER (&&, ||, !)
        // ==========================================
        boolean kosul1 = true;
        boolean kosul2 = false;

        System.out.println("\n--- MANTISAL İŞLEMLER ---");
        // VE (AND) Operatörü: Her iki taraf da true olmalı.
        System.out.println("kosul1 VE kosul2: " + (kosul1 && kosul2)); // false

        // VEYA (OR) Operatörü: En az birinin true olması yeterlidir.
        System.out.println("kosul1 VEYA kosul2: " + (kosul1 || kosul2)); // true

        // DEĞİL (NOT) Operatörü: Durumun tersini alır.
        System.out.println("kosul1'in DEĞİLİ: " + (!kosul1)); // false
    }
}