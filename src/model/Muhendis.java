package model;

public class Muhendis extends FabrikaPersoneli{
    private String uzmanlikAlani;
    private boolean baslatmaOnayi;

    public Muhendis(String adSoyad, String kullaniciAdi, String sifre, String vardiya, String bolum,byte deneyimYili, String uzmanlikAlani) {
        super(adSoyad, kullaniciAdi, sifre, vardiya, bolum, deneyimYili);
        this.uzmanlikAlani= uzmanlikAlani;
        this.baslatmaOnayi= false;
    }
    @Override
    public String yetkiOzeti() {
        String onayDurumu = baslatmaOnayi? "aktif" : "beklemede";
        return "Mühendis (" + uzmanlikAlani + ") - Üretim onayı, reçete değiştirme, "
                + "kalite raporu | Başlatma onayı: " + onayDurumu;
    }

    @Override
    public boolean islemYetkisiVarMi(String islemDurumu) {
        if (islemDurumu == null) {
            return false;
        }

        switch (islemDurumu.trim().toUpperCase()) {
            case "URETIM ONAY":
            case "RECETE DEGISTIR":
            case "KALITE RAPOR":
                return true;
            default:
                return false;
        }
    }
    @Override
    public String toString(){
        return super.toString()+" | Uzmanlık alanı: "+uzmanlikAlani;
    }

    public boolean isBaslatmaOnayiVarMi() {
        return this.baslatmaOnayi;
    }

    public void baslatmaOnayiVer() {
        this.baslatmaOnayi= true;
    }

    public void baslatmaOnayiniIptalEt() {
        this.baslatmaOnayi= false;
    }
    public String getUzmanlikAlani(){
        return this.uzmanlikAlani;
    }
    public void setUzmanlikAlani(String uzmanlikAlani){
        if (uzmanlikAlani == null || uzmanlikAlani.trim().isEmpty()) {
            throw new IllegalArgumentException("Uzmanlık alanı bos olamaz!");
        }
        this.uzmanlikAlani = uzmanlikAlani.trim();
    }
}
