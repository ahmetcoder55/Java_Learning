package Basics;

public class StringMethods {
    public static void main(String[] args) {
        String metin = "  Java ile Programlama Harika!  ";

        System.out.println("--- TEMEL STRING METODLARI ---");

        // 1. length(): Karakter sayısını (boşluklar dahil) verir
        System.out.println("Uzunluk: " + metin.length());

        // 2. trim(): Başındaki ve sonundaki fazla boşlukları temizler
        String temizMetin = metin.trim();
        System.out.println("Trim sonrası: '" + temizMetin + "'");

        // 3. toUpperCase() / toLowerCase(): Büyük ve küçük harfe çevirir
        System.out.println("Büyük harf: " + temizMetin.toUpperCase());
        System.out.println("Küçük harf: " + temizMetin.toLowerCase());

        // 4. charAt(index): Belirtilen indisteki (0'dan başlar) karakteri getirir
        System.out.println("İlk karakter (index 0): " + temizMetin.charAt(0));

        // 5. substring(baslangic, bitis): Metnin belirli bir parçasını alır
        // Bitiş indisi dahil değildir
        System.out.println("İlk 4 karakter: " + temizMetin.substring(0, 4));

        // 6. contains(): Metnin aranan ifadeyi içerip içermediğini kontrol eder
        System.out.println("'Programlama' içeriyor mu?: " + temizMetin.contains("Programlama"));

        // 7. startsWith() / endsWith(): Başlangıç ve bitiş kontrolü
        System.out.println("'Java' ile başlıyor mu?: " + temizMetin.startsWith("Java"));
        System.out.println("'!' ile bitiyor mu?: " + temizMetin.endsWith("!"));

        // 8. replace(): Metin içindeki bir kısmı başka bir metinle değiştirir
        System.out.println("Değiştirilmiş metin: " + temizMetin.replace("Harika", "Güçlü"));

        // 9. equals() vs equalsIgnoreCase(): Metin eşitliği kontrolü
        // String karşılaştırmalarında '==' yerine 'equals()' kullanılmalıdır
        String dil1 = "Java";
        String dil2 = "java";
        System.out.println("Tam eşit mi (equals)?: " + dil1.equals(dil2));
        System.out.println("Büyük/küçük harf duyarsız eşit mi?: " + dil1.equalsIgnoreCase(dil2));

        // 10. isEmpty() / isBlank(): Boşluk kontrolü
        String bosMetin = "   ";
        System.out.println("isEmpty (uzunluk 0 mı?): " + bosMetin.isEmpty());
        System.out.println("isBlank (sadece boşluk mu?): " + bosMetin.isBlank());
    }
}