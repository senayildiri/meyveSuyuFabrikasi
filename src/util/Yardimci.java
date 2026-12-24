package util;

public class Yardimci {

    // Tum projede ortak kullanilacak ANSI renk kodlari
    public static final String SIFIRLA = "\u001B[0m";
    public static final String KIRMIZI = "\u001B[31m";
    public static final String YESIL = "\u001B[32m";
    public static final String SARI = "\u001B[33m";
    public static final String MAVI = "\u001B[34m";

    // 1D dizi: Tesis vardiyalari
    private static final String[] VARDIYALAR = {"Sabah", "Aksam", "Gece"};

    // 2D dizi: [vardiya][hat] seklinde uretim miktarlari (kg)
    private static final double[][] VARDIYA_URETIM_TABLOSU = {
            {150.0, 200.0, 120.0},
            {180.0, 160.0, 140.0},
            {110.0, 95.0,  100.0}
    };

    private Yardimci() {
        // Yardimci sinif oldugu icin disaridan nesne uretilmez
    }

    // 1D ve 2D diziler uzerinde dongulerle vardiya raporu
    public static void vardiyaRaporuYazdir() {
        System.out.println(MAVI + "=== VARDIYA URETIM TABLOSU (KG) ===" + SIFIRLA);

        double genelToplam = 0.0;

        for (int i = 0; i < VARDIYALAR.length; i++) {
            double vardiyaToplami = 0.0;
            System.out.print(SARI + VARDIYALAR[i] + SIFIRLA + " -> ");

            for (int j = 0; j < VARDIYA_URETIM_TABLOSU[i].length; j++) {
                double deger = VARDIYA_URETIM_TABLOSU[i][j];
                vardiyaToplami += deger;
                System.out.print("Hat-" + (j + 1) + ": " + deger + " kg");
                if (j < VARDIYA_URETIM_TABLOSU[i].length - 1) {
                    System.out.print(" | ");
                }
            }

            genelToplam += vardiyaToplami;
            System.out.println("  => Toplam: " + vardiyaToplami + " kg");
        }

        System.out.println(YESIL + "Genel Vardiya Toplami: " + genelToplam + " kg" + SIFIRLA);
    }

    // Renkli metin sarmalayicilari (diger siniflardan ic ice kullanim icin)
    public static String kirmizi(String metin) {
        return KIRMIZI + metin + SIFIRLA;
    }

    public static String yesil(String metin) {
        return YESIL + metin + SIFIRLA;
    }

    public static String sari(String metin) {
        return SARI + metin + SIFIRLA;
    }

    public static String mavi(String metin) {
        return MAVI + metin + SIFIRLA;
    }

    // Dogrudan konsola basan yardimci metotlar
    public static void bilgiYaz(String mesaj) {
        System.out.println(MAVI + "[BILGI] " + SIFIRLA + mesaj);
    }

    public static void basariYaz(String mesaj) {
        System.out.println(YESIL + "[TAMAM] " + SIFIRLA + mesaj);
    }

    public static void uyariYaz(String mesaj) {
        System.out.println(SARI + "[UYARI] " + SIFIRLA + mesaj);
    }

    public static void hataYaz(String mesaj) {
        System.out.println(KIRMIZI + "[HATA] " + SIFIRLA + mesaj);
    }
}