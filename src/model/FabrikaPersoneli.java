package model;

public class FabrikaPersoneli extends Kullanici{

    private String vardiya;
    private String bolum;
    private byte deneyimYili;
    private int calismaSaati;
    private boolean mesaiBasindaMi;

    protected FabrikaPersoneli(String adSoyad, String kullaniciAdi, String sifre, String vardiya, String bolum, byte deneyimYili) {
        super(adSoyad, kullaniciAdi, sifre);
        this.vardiya= vardiya;
        this.bolum= bolum;
        this.deneyimYili=deneyimYili;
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
    @Override
    public String toString(){
        return super.toString()+ " | Bolum: " + bolum + " | Vardiya: " +vardiya+ "| Deneyim: " + deneyimYili + " yil |" +
                " Calışma Saati: "+calismaSaati;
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

    public String getBolum() {
        return this.bolum;
    }
    public String getVardiya() {
        return this.vardiya;
    }
    public byte getDeneyimYili() {
        return this.deneyimYili;
    }
    public void setVardiya(String vardiya) {
        if (vardiya == null || vardiya.trim().isEmpty()) {
            throw new IllegalArgumentException("Vardiya bilgisi bos olamaz!");
        }
        this.vardiya = vardiya.trim();
    }
    public void setBolum(String bolum) {
        if (bolum == null || bolum.trim().isEmpty()) {
            throw new IllegalArgumentException("Bolum bilgisi bos olamaz!");
        }
        this.bolum = bolum.trim();
    }
    public void setDeneyimYili(byte deneyimYili) {
        if (deneyimYili < 0 || deneyimYili > 60) {
            throw new IllegalArgumentException("Deneyim yili 0 ile 60 arasinda olmalidir!");
        }
        this.deneyimYili = deneyimYili;
    }
    public int getCalismaSaati() {
        return this.calismaSaati;
    }

}