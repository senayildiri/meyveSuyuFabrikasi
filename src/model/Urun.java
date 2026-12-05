package model;

//Fabrikadaki tüm hammadde ve nihai ürünlerin en üst soyut (abstract) sınıfı.
//Kalıtım hiyerarşisinin 1. katıdır: Urun -> MeyveUrunu -> Elma/Portakal/Karpuz

//Fabrikada tek başına "Urun" diye soyut bir nesne üretilmesini engellemek için (new Urun() yapılamaz) ve ortak alanları
//alt sınıflara miras vermek için soyut yaptık.

import java.time.LocalDate;

public abstract class Urun {
    //Otomatik artan ID sayacı
    private static int urunSayaci=0;

    //Değiştirilemez ürün ID
    //final: bir kez atama yapma ve sonrasında değiştirilememesi için
    private final int urunId;
    private String urunAdi;
    private double miktarKg;
    private LocalDate girişTarihi;

    public Urun (String urunAdi, double miktarKg, LocalDate girisTarihi){
        //this.urunAdi=;

    }





}
