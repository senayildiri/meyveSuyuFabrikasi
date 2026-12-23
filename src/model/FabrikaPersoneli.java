package model;

public class FabrikaPersoneli extends Kullanici{

    private String vardiya;
    private String bolum;
    private int calismaSaati;
    private boolean mesaiBasindaMi;

    protected FabrikaPersoneli(String adSoyad, String kullaniciAdi, String sifre, String vardiya, String bolum) {
        super(adSoyad, kullaniciAdi, sifre);
        this.vardiya= vardiya;
        this.bolum= bolum;
        this.calismaSaati= 0;
        this.mesaiBasindaMi= false;
    }

    @Override
    public String yetkiOzeti() {
        return "Fabrika Personeli ";
    }

    @Override
    public boolean islemYetkisiVarMi(String islemKodu) {
        return false;
    }
    public String getVardiya() {
        return this.vardiya;
    }

    public String getDepartman() {
        return this.bolum;
    }

    public int getCalismaSaati() {
        return this.calismaSaati;
    }

    public boolean isMesaiBasindaMi() {
        return this.mesaiBasindaMi;
    }

    public void mesaiBaslat() {
        this.mesaiBasindaMi = true;
    }

    public void mesaiBitir() {
        this.mesaiBasindaMi = false;
    }

    public void saatEkle(int ekSaat) {
        if (ekSaat <= 0) {
            throw new IllegalArgumentException("Eklenecek çalışma saati 0'dan büyük olmalı.");
        }
        this.calismaSaati += ekSaat;
    }
}