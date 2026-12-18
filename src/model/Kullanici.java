package model;

public abstract class Kullanici {
    //kullaniciId'sini final yaptıgımızdan dolayı değerini değiştiremiyoruz
    private final int kullaniciId ;
    //kullaniciSayaci static yaptığımız için artık nesneye değil classa ait oldu
    private static int kullaniciSayaci = 0;

    private String adSoyad ;
    private String kullaniciAdi;
    private String sifre;

    //final olan alanı doldurmak ve ilk değerini atamak için yapıcı metot
    //final olduğu için de ilk değerini atadıktan sonra bir daha değiştirilemez.
    protected Kullanici(String adSoyad, String kullaniciAdi, String sifre) {
        this.adSoyad= adSoyad;
        this.kullaniciAdi= kullaniciAdi;
        setSifre(sifre);
        this.kullaniciId = ++kullaniciSayaci;

    }
    public void setSifre(String sifre){
        if(sifre == null || sifre.length() <= 4){
            System.out.println("Şifreniz 4 karakterden fazla olmalı");
        }
        this.sifre=sifre;
    }
}
