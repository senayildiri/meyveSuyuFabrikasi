package model;

import exception.GecersizUretimException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**Fabrikada yapılan her bir meyve sıkım işleminin ve randıman analizinin
  kaydını tutan sınıf*/
public class UretimKaydi {

    private static int kayitSayaci = 1;

    private final int kayitId;
    private String meyveAdi;
    private double islenenKg;
    private double teorikLitre;
    private double fireKg;
    private double gercekLitre;
    private double randimanYuzdesi;
    private LocalDateTime uretimZamani;

    public UretimKaydi(String meyveAdi, double islenenKg, double teorikLitre,
                       double fireKg, double gercekLitre, double randimanYuzdesi) {
        this.kayitId = kayitSayaci++;
        this.meyveAdi = meyveAdi;
        this.islenenKg = islenenKg;
        this.teorikLitre = teorikLitre;
        this.fireKg = fireKg;
        this.gercekLitre = gercekLitre;
        this.randimanYuzdesi = randimanYuzdesi;
        this.uretimZamani = LocalDateTime.now();
    }

    // Getter metotları
    public int getKayitId() { return kayitId; }
    public String getMeyveAdi() { return meyveAdi; }
    public void setMeyveAdi(String meyveAdi) {
        if (meyveAdi == null || meyveAdi.trim().isEmpty()) {
            throw new GecersizUretimException("Meyve adi bos birakilamaz!");
        }
        this.meyveAdi = meyveAdi.trim();
    }
    public double getIslenenKg() { return islenenKg; }
    public void setIslenenKg(double islenenKg) {
        if (islenenKg <= 0) {
            throw new GecersizUretimException("Islenen meyve miktari 0'dan buyuk olmalidir!");
        }
        this.islenenKg = islenenKg;
    }
    public double getTeorikLitre() { return teorikLitre; }
    public void setTeorikLitre(double teorikLitre) {
        if (teorikLitre < 0) {
            throw new GecersizUretimException("Teorik meyve suyu miktari negatif olamaz!");
        }
        this.teorikLitre = teorikLitre;
    }
    public double getFireKg() { return fireKg; }
    public void setFireKg(double fireKg) {
        if (fireKg < 0) {
            throw new GecersizUretimException("Fire miktari negatif olamaz!");
        }
        this.fireKg = fireKg;
    }
    public double getGercekLitre() { return gercekLitre; }
    public void setGercekLitre(double gercekLitre) {
        if (gercekLitre < 0) {
            throw new GecersizUretimException("Gerceklesen urun miktari negatif olamaz!");
        }
        this.gercekLitre = gercekLitre;
    }
    public double getRandimanYuzdesi() { return randimanYuzdesi; }
    public void setRandimanYuzdesi(double randimanYuzdesi) {
        if (randimanYuzdesi < 0 || randimanYuzdesi > 100) {
            throw new GecersizUretimException("Randiman yuzdesi 0 ile 100 arasinda olmalidir!");
        }
        this.randimanYuzdesi = randimanYuzdesi;
    }
    public LocalDateTime getUretimZamani() { return uretimZamani; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        return String.format("[Kayıt #%d] %s | İşlenen: %.1f kg | Teorik: %.1f L | Fire: %.1f kg | Gerçek: %.1f L | Randıman: %% %.1f | Tarih: %s",
                kayitId, meyveAdi, islenenKg, teorikLitre, fireKg, gercekLitre, randimanYuzdesi, uretimZamani.format(fmt));
    }
}