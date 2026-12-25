package model;

public class Isci extends FabrikaPersoneli{
    //Hat kodu, meyve suyu tesisindeki fiziksel üretim/dolum hattına
    // verdiğin kısa kimlik etiketidir ("HAT-1", "DOLUM-2", "PAKET-A" gibi
    private String calismaHatti;
    private boolean gorevliMi;

    public Isci(String adSoyad, String kullaniciAdi, String sifre, String vardiya, String bolum, byte deneyimYili, String calismaHatti) {
        super(adSoyad, kullaniciAdi, sifre, vardiya, bolum, deneyimYili);
        this.calismaHatti= calismaHatti;
        this.gorevliMi= false;
    }

    @Override
    public String yetkiOzeti() {
        String gorevDurumu = gorevliMi ? "aktif" : "beklemede";
        return "İşçi (" + calismaHatti + ") - Hat başlatma, hat besleme, "
                + "vardiya kontrol | Görev durumu: " + gorevDurumu;
    }

    @Override
    public boolean islemYetkisiVarMi(String islemDurumu) {
        if (islemDurumu == null) {
            return false;
        }

        switch (islemDurumu.trim().toUpperCase()) {
            case "HAT BASLAT":
            case "HAT BESLE":
                return true;
            default:
                return false;
        }
    }
    @Override
    public String toString(){
        return super.toString()+" Calışma Hattı: "+calismaHatti;
    }
    public String getCalismaHatti() {
        return this.calismaHatti;
    }

    public boolean isGorevliMi() {
        return this.gorevliMi;
    }

    public void goreveBasla() {
        this.gorevliMi = true;
    }

    public void goreviBitir() {
        this.gorevliMi = false;
    }

    public void calismaHattiDegistir(String yeniHatKodu) {
        if (yeniHatKodu == null || yeniHatKodu.trim().isEmpty()) {
            throw new IllegalArgumentException("Eksik girdiniz.");
        }
        this.calismaHatti = yeniHatKodu.trim();
    }
}
