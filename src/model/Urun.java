package model;

//Fabrikadaki tüm hammadde ve nihai ürünlerin en üst soyut (abstract) sınıfı.
//Kalıtım hiyerarşisinin 1. katıdır: Urun -> MeyveUrunu -> Elma/Portakal/Karpuz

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

    //Yapıcı metot (Constructor):Tüm bilgileri alarak nesne oluşturuyoruz
    public Urun (String urunAdi, double miktarKg, LocalDate girisTarihi){
        this.urunId = ++urunSayaci;
        //setter ile doğrulama
        setUrunAdi(urunAdi);
        setMiktarKg(miktarKg);
        setGirisTarihi(girisTarihi);
    }

    //2.Yapıcı metot (Constructor Overloading):Tarih girilmezse bugünün tarihini otomatik atar
    public Urun(String urunAdi, double miktarKg) {
        // this(...) ile yukarıdaki 3 parametreli yapıcıyı çağırarak kod tekrarını önledik
        this(urunAdi, miktarKg, LocalDate.now());
    }

    //Soyut (abstract) metotlar:Gövdeleri yoktur, alt sınıflar kendi türüne göre doldurmak zorundadır
    public abstract String getUrunKategorisi();
    public abstract double stokDegeriHesapla();

    //protected metot: Yalnızca bu sınıf ve alt sınıfları erişebilir
    protected String temelBilgiGetir(){
        return "ID: " + urunId + " Ürün: " + urunAdi + " Miktar: " + miktarKg + " kg";
    }

    //static metot:Nesne oluşturmadan sınıf adıyla (Urun.getToplamUrunSayisi()) çağrılabilir
    public static int getToplamUrunSayisi(){
        return urunSayaci;
    }

    public int getUrunId() {
        return urunId;
    }

    public String getUrunAdi() {
        return urunAdi;
    }

    public void setUrunAdi(String urunAdi){
        //trim baştaki ve sondaki boşluklsrı siler
        if(urunAdi == null || urunAdi.trim().isEmpty()){
            throw new IllegalArgumentException("Ürün adı boş bırakılamaz.");
        }
        this.urunAdi=urunAdi.trim();
    }

    public double getMiktarKg(){
        return miktarKg;
    }

    public void setMiktarKg(double miktarKg){
        if(miktarKg < 0){
            throw new IllegalArgumentException("Ürün miktarı negatif olamaz.");
        }
        this.miktarKg=miktarKg;
    }

    public LocalDate getGirisTarihi(){
        return girisTarihi;
    }

    public void setGirisTarihi(LocalDate girisTarihi){
        if(girisTarihi == null){
            throw new IllegalArgumentException("Giriş tarihi boş olamaz.");
        }
        this.girisTarihi=girisTarihi;
    }

    @Override
    public String toString(){
        return temelBilgiGetir() + " Giriş Tarihi: " + girisTarihi;
    }

    //İki ürünün bellek adresini değil, ID numaralarının eşitliğini kontrol eder
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        //Önce tür sorulur (ClassCastException önlemi)
        if(!(o instanceof Urun)) return false;
        //Güvenli aşağı çevirme (downcasting)
        Urun digerUrun = (Urun) o;
        return this.urunId == digerUrun.urunId;
    }

    //equals ezildiğinde HashSet ve HashMap'in doğru çalışması için hashCode da birlikte ezilir
    @Override
    public int hashCode(){
        return Integer.hashCode(urunId);
    }









}
