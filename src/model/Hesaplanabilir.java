package model;

/**
 * Üretime giren meyvelerin teorik meyve suyu, posa (fire) ve
 * gerçek randıman yüzdesi hesaplamalarını zorunlu kılan arayüz (interface).
 */
public interface Hesaplanabilir {

    // 1. Zorunlu metot: Girilen kilodan teorik olarak kaç litre su çıkacağını hesaplar
    double teorikSuHesapla(double islenecekKg);

    // 2. Zorunlu metot: Girilen kilodan kaç kg kabuk/posa (fire) çıkacağını hesaplar
    double fireHesapla(double islenecekKg);

    // 3. Zorunlu metot: Teorik beklenti ile makineden çıkan gerçek litreyi kıyaslar (%)
    double randimanYuzdesiHesapla(double teorikLitre, double gercekLitre);
}