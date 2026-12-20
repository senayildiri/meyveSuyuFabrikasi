package model;

//Fabrikadaki tüm hammadde ve ürünlerin en üst sınıfı.

//Fabrikada tek başına "Urun" diye soyut bir nesne üretilmesini engellemek için (new Urun() yapılamaz) ve ortak alanları
//alt sınıflara miras vermek için soyut yaptık.

import java.time.LocalDate;

public abstract class Urun {
    //Otomatik artan ID sayacı static olmasaydı her yeni ürün oluşturulduğunda kendi içinde sıfırdan başlayan ayrı bir sayaç oluşurdu
    private static int urunSayaci=0;

    //Değiştirilemez ürün ID
    private final int urunId;
    private String urunAdi;
    private double miktarKg;
    private LocalDate girisTarihi;

    //Yapıcı metot tüm bilgileri alarak nesne oluşturuyoruz
    public Urun (String urunAdi, double miktarKg, LocalDate girisTarihi){
        //sayaç artar ürüne kalıcı id verir
        this.urunId = ++urunSayaci;
        //set ile kontrolden geçer
        setUrunAdi(urunAdi);
        setMiktarKg(miktarKg);
        setGirisTarihi(girisTarihi);
    }

    //2.Yapıcı metot tarih girilmezse bugünün tarihini otomatik atar
    public Urun(String urunAdi, double miktarKg) {
        //this ile yukarıdaki bilgileri alır
        this(urunAdi, miktarKg, LocalDate.now());
    }

    //abstract metotları alt sınıflar kendileri doldurur (her meyvenin fiyatı farklı gb)
    public abstract String getUrunKategorisi();
    public abstract double maliyetHesapla();

    //protected sınıf ve alt sınıf kullanır
    protected String temelBilgi(){
        return "ID: " + urunId + " Ürün: " + urunAdi + " Miktar: " + miktarKg + " kg";
    }

    //nesne oluşturmadan sınıf adıyla çağırmak için static
    public static int getToplamUrunSayisi(){
        return urunSayaci;
    }

    //değiştirilemez set'i yok
    public int getUrunId() {
        return urunId;
    }

    public String getUrunAdi() {
        return urunAdi;
    }

    public void setUrunAdi(String urunAdi){
        //trim baştaki ve sondaki boşluklsrı siler
        if(urunAdi == null || urunAdi.trim().isEmpty()){
            //unchecked exception runtime'da runtimeexception'dan türer
            throw new IllegalArgumentException("Ürün adı boş bırakılamaz.");
        } //değilse boşluksuz yazar
        this.urunAdi=urunAdi.trim();
    }

    public double getMiktarKg(){
        return miktarKg;
    }

    public void setMiktarKg(double miktarKg){
        if(miktarKg < 0){
            throw new IllegalArgumentException("Ürün kilogramı negatif olamaz.");
        }
        this.miktarKg=miktarKg;
    }

    public LocalDate getGirisTarihi(){
        return girisTarihi;
    }

    //tarih bilerek boş bırakılırsa
    public void setGirisTarihi(LocalDate girisTarihi){
        if(girisTarihi == null){
            throw new IllegalArgumentException("Giriş tarihi boş olamaz.");
        }
        this.girisTarihi=girisTarihi;
    }

    @Override
    public String toString(){
        return temelBilgi() + " Giriş Tarihi: " + girisTarihi;
    }

    //İki ürünün bellek adresini değil, ID numaralarının eşitliğini kontrol eder
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        //Önce tür sorulur (ClassCastException önlemi)
        if(!(o instanceof Urun)) return false;
        //Güvenli aşağı çevirme (downcasting)
        Urun diger = (Urun) o;
        return this.urunId == diger.urunId;
    }

    //equals ezildiğinde HashSet ve HashMap'in doğru çalışması için hashCode da birlikte ezilir
    @Override
    public int hashCode(){
        return Integer.hashCode(urunId);
    }



}
