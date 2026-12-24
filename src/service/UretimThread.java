package service;

/**
 * Fabrikadaki bir üretim bandının (makinenin) eş zamanlı çalışmasını
 * simüle eden sınıf. Runnable arayüzünü uygular.
 */
public class UretimThread implements Runnable {

    private final String bantAdi;      // Örn: "Bant-1 (Elma Hattı)"
    private final String meyveAdi;     // Örn: "Elma"
    private final double islenecekKg;  // İşlenecek miktar

    // Tüm thread'lerin aynı anda erişip veri bozmaması için ortak kilit nesnesi
    private static final Object KILIT = new Object();

    public UretimThread(String bantAdi, String meyveAdi, double islenecekKg) {
        this.bantAdi = bantAdi;
        this.meyveAdi = meyveAdi;
        this.islenecekKg = islenecekKg;
    }

    @Override
    public void run() {
        System.out.println("[" + bantAdi + "] Başlatıldı -> " + islenecekKg + " kg " + meyveAdi + " işlenecek.");

        // synchronized blok: İki makine aynı anda ortak kaynağa girip veriyi karıştırmasın
        synchronized (KILIT) {
            System.out.println("[" + bantAdi + "] Depo kilidini aldı, meyveler sıkılıyor...");
            try {
                // İşlem süresini simüle etmek için 1.5 saniye beklet (1500 ms)
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                System.out.println("[" + bantAdi + "] İşlem yarıda kesildi!");
                Thread.currentThread().interrupt();
            }
            System.out.println("[" + bantAdi + "] İşlem tamamlandı! (" + meyveAdi + ")");
        }
    }
}