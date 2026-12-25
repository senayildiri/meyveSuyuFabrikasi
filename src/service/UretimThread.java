package service;

// Fabrikadaki bir uretim hattinin (makinenin) es zamanli calismasini
// simule eden sinif. Runnable arayuzunu uygular.
public class UretimThread implements Runnable {

    private final String hatAdi;       // Orn: "Hat-1 (Elma Hatti)"
    private final String meyveAdi;     // Orn: "Elma"
    private final double islenecekKg;  // Islenecek miktar

    // Tum hatlarin ortak kullandigi degiskenler (synchronized gerekcesi)
    private static double toplamIslenenKg = 0.0;
    private static int tamamlananIslemSayisi = 0;

    // Tum thread'lerin ayni anda erisip veri bozmamasi icin ortak kilit nesnesi
    private static final Object KILIT = new Object();

    public UretimThread(String hatAdi, String meyveAdi, double islenecekKg) {
        this.hatAdi = hatAdi;
        this.meyveAdi = meyveAdi;
        this.islenecekKg = islenecekKg;
    }
    @Override
    public void run() {
        System.out.println("[" + hatAdi + "] Baslatildi -> " + islenecekKg + " kg " + meyveAdi + " islenecek.");

        // synchronized blok: Iki hat ayni anda ortak toplam sayaclara erisip veriyi bozmasin
        synchronized (KILIT) {
            System.out.println("[" + hatAdi + "] Depo kilidini aldi, meyveler sıkılıyor...");
            try {
                // Islem suresini simule etmek icin 1.5 saniye beklet (1500 ms)
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                System.out.println("[" + hatAdi + "] Islem yarida kesildi!");
                Thread.currentThread().interrupt();
            }

            // Ortak kaynak guncellemesi (race condition onlenen kritik bolge)
            toplamIslenenKg = toplamIslenenKg + islenecekKg;
            tamamlananIslemSayisi++;

            System.out.println("[" + hatAdi + "] Islem tamamlandi! (" + meyveAdi
                    + ") | Toplam islenen: " + toplamIslenenKg + " kg");
        }
    }

    public static double getToplamIslenenKg() {
        return toplamIslenenKg;
    }

    public static int getTamamlananIslemSayisi() {
        return tamamlananIslemSayisi;
    }

    // Yeni simulasyon oncesi sayaclari sifirlamak icin yardimci metot
    public static void sayaclariSifirla() {
        synchronized (KILIT) {
            toplamIslenenKg = 0.0;
            tamamlananIslemSayisi = 0;
        }
    }
}