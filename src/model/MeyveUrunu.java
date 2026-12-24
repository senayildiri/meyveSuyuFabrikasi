package model;

import exception.GecersizUretimException;
import exception.YetersizHammaddeException;
import java.time.LocalDate;

//urun sınıfından miras aldı, meyvenin yaş hali
public abstract class MeyveUrunu extends Urun implements Hesaplanabilir,Depolanabilir, Comparable<MeyveUrunu>{
    //Başlangıçta 1 kez atanır
    private static final double MIN_SEKER_ORANI;
        static{
            MIN_SEKER_ORANI= 4.0;
        }
    private LocalDate sonKullanmaTarihi;
    private double sekerOrani;
    private double suVerimOrani;

    public MeyveUrunu(String urunAdi, double miktarKg, LocalDate girisTarihi, LocalDate sonKullanmaTarihi, double sekerOrani, double suVerimOrani){
        //urunden yapıcı metot alma
        super(urunAdi, miktarKg, girisTarihi);
        setSonKullanmaTarihi(sonKullanmaTarihi);
        setSekerOrani(sekerOrani);
        setSuVerimOrani(suVerimOrani);
    }

    //urundeki soyut metodu doldurma
    @Override
    public String getUrunKategorisi(){
        return "Yaş Meyve Hammaddesi";
    }

    //Hesaplanabilirden gelen formüller
    @Override
    public double teorikSuHesapla(double islenecekKg) {
        return islenecekKg* suVerimOrani;
    }

    //Kabuk ve posadan verilen fire
    @Override
    public double fireHesapla(double islenecekKg){
        return islenecekKg- teorikSuHesapla(islenecekKg);
    }

    @Override
    public double verimHesapla(double teorikLitre, double gercekLitre){
        //0 bölme hatası almamak için
        if(teorikLitre <= 0){
            return 0;
        }
        return (gercekLitre/ teorikLitre)* 100.0;
    }

    //Depolanabilirden gelen işlemler
    @Override
    public void stogaEkle(double miktar){
        if (miktar <= 0) {
            throw new IllegalArgumentException("Miktar 0'dan büyük olmalı!");
        }
        if(getMiktarKg() + miktar > DEPO_KAPASITE){
            throw new IllegalArgumentException("Depo kapasitesi aşıldı!");
        }
        setMiktarKg(getMiktarKg() + miktar);
    }

    //throw gerçekten hatayı fırlatan ve mesajı veren yer superle exceptiona gider
    //throws sadece uyarı verir çağırılan yerde try catch gerekir
    @Override
    public void stoktanDus(double miktar) throws YetersizHammaddeException{
        if(!stokYeterliMi(miktar)){
            throw new YetersizHammaddeException("Depoda yeterli meyve yok!");
        }
        setMiktarKg(getMiktarKg()-miktar);
    }

    @Override
    public boolean stokYeterliMi(double istenenMiktar) {
        return istenenMiktar> 0 && getMiktarKg() >= istenenMiktar;
    }

    //comparable ile sıralama bozulması yakın olanlar üstte sıralanır
    @Override
    public int compareTo(MeyveUrunu diger){
        return this.sonKullanmaTarihi.compareTo(diger.sonKullanmaTarihi);
    }

    public LocalDate getSonKullanmaTarihi(){
        return sonKullanmaTarihi;
    }

    public void setSonKullanmaTarihi(LocalDate sonKullanmaTarihi){
        if(sonKullanmaTarihi == null){
            throw new GecersizUretimException("Son kullanma tarihi boş bırakılamaz!");
        }
        this.sonKullanmaTarihi=sonKullanmaTarihi;
    }

    public double getSekerOrani(){
        return sekerOrani;
    }

    public void setSekerOrani(double sekerOrani){
        if(sekerOrani < MIN_SEKER_ORANI || sekerOrani > 100){
            throw new GecersizUretimException("Şeker oranı "+ MIN_SEKER_ORANI+ " ile 100 arasında olmalı!");
        }
        this.sekerOrani=sekerOrani;
    }

    public double getSuVerimOrani(){
        return suVerimOrani;
    }

    public void setSuVerimOrani(double suVerimOrani){
        //ondalık tuttuğumuz için 0 1 arasında olmalı
        if(suVerimOrani <= 0 || suVerimOrani >1){
            throw new GecersizUretimException("Su verimi 0 ile 1 arasında olmalıdır!");
        }
        this.suVerimOrani=suVerimOrani;
    }

    @Override
    public String toString(){
        //üst sınıfın toString ine skt ve verim ekleme
        return super.toString() + " Son Kullanma Tarihi: "+sonKullanmaTarihi+ " Verim: %"+ (suVerimOrani*100) ;
    }



}
