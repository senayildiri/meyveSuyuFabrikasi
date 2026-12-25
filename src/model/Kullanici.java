package model;

public abstract class Kullanici {
    //kullaniciId'sini final yaptıgımızdan dolayı değerini değiştiremiyoruz
    private final int kullaniciId ;
    //kullaniciSayaci static yaptığımız için artık nesneye değil classa ait oldu
    private static int kullaniciSayisi = 0;

    private String adSoyad ;
    private String kullaniciAdi;
    private String sifre;

    //final olan alanı doldurmak ve ilk değerini atamak için yapıcı metot
    //final olduğu için de ilk değerini atadıktan sonra bir daha değiştirilemez.
    protected Kullanici(String adSoyad, String kullaniciAdi, String sifre) {
        this.adSoyad= adSoyad;
        this.kullaniciAdi= kullaniciAdi;
        setSifre(sifre);
        this.kullaniciId = ++kullaniciSayisi;

    }
    //şifresiz yapıcı metot
    protected Kullanici(String adSoyad, String kullaniciAdi) {
        this(adSoyad, kullaniciAdi, "12345"); // Yukaridaki 3 parametreli yapiciyi cagirir
    }
    public void setSifre(String sifre){
        if(sifre == null || sifre.length() <= 4){
            throw new IllegalArgumentException("Şifreniz boş olamaz ve 4 karakterden fazla olmalı");
        }
        else{
        this.sifre=sifre;
        }
    }
    //toString metodu
    @Override
    public String toString(){
        return "KULLANICI:\nKullanıcı Id:"+kullaniciId+"\tKullanıcı adı:"+kullaniciAdi+
                "\nAd Soyad: "+adSoyad;
    }

    //abstract sınıf alt sınıflar kendilerine göre override edecek
    public abstract String yetkiOzeti();
    public abstract boolean islemYetkisiVarMi(String islemKodu);

    //somut metot
    public final boolean girisDogrula(String girilenSifre) {
        if (girilenSifre == null || this.sifre == null) {
            return false;
        }
        return this.sifre.equals(girilenSifre);
    }

    //değişkenler private olduğu için getter ve setter metotları
    public int getKullaniciId() {
        return kullaniciId;
    }
    public String getKullaniciAdi(){
        return this.kullaniciAdi;
    }
    public void setKullaniciAdi(String kullaniciAdi){
        this.kullaniciAdi= kullaniciAdi;
    }
    public String getAdSoyad(){
        return this.adSoyad;
    }
    public void setAdSoyad(String adSoyad){
        this.adSoyad= adSoyad;
    }
    public static int getKullaniciSayisi(){
        return kullaniciSayisi;
    }
}
