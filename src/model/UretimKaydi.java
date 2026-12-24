package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Fabrikada yapılan her bir meyve sıkım işleminin ve randıman analizinin
 * kaydını tutan sınıf.
 */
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
    public double getIslenenKg() { return islenenKg; }
    public double getTeorikLitre() { return teorikLitre; }
    public double getFireKg() { return fireKg; }
    public double getGercekLitre() { return gercekLitre; }
    public double getRandimanYuzdesi() { return randimanYuzdesi; }
    public LocalDateTime getIslemZamani() { return uretimZamani; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        return String.format("[Kayıt #%d] %s | İşlenen: %.1f kg | Teorik: %.1f L | Fire: %.1f kg | Gerçek: %.1f L | Randıman: %% %.1f | Tarih: %s",
                kayitId, meyveAdi, islenenKg, teorikLitre, fireKg, gercekLitre, randimanYuzdesi, uretimZamani.format(fmt));
    }
}