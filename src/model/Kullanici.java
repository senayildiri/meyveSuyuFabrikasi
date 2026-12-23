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
    public void setSifre(String sifre){
        if(sifre == null || sifre.length() <= 4){
            System.out.println("Şifreniz 4 karakterden fazla olmalı");
        }
        else{
        this.sifre=sifre;
        }
    }

    //abstract sınıf alt sınıflar kendilerine göre override edecek
    public abstract String yetkiOzeti();
    public abstract boolean islemYetkisiVarMi(String islemKodu);

    //değişkenler private olduğu için getter ve setter metotları
    public int getKullaniciId() {
        return kullaniciId;
    }
    public String getKullaniciAdi(){
        return this.kullaniciAdi=kullaniciAdi;
    }
    public void setKullaniciAdi(String kullaniciAdi){
        this.kullaniciAdi= kullaniciAdi;
    }
    public String getAdSoyad(){
        return this.adSoyad=adSoyad;
    }
    public void setAdSoyad(String adSoyad){
        this.adSoyad= adSoyad;
    }
    public static int getKullaniciSayisi(){
        return kullaniciSayisi;
    }
}
