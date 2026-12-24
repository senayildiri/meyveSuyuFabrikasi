package model;

import exception.YetersizHammaddeException;
import java.time.LocalDate;

public class SiselenmisMeyveSuyu extends Urun implements Depolanabilir{
    private MeyveTuru meyveTuru;
    private double siseHacmi;
    private int siseAdedi;
    private double birimFiyat;

    public SiselenmisMeyveSuyu(String urunAdi, LocalDate girisTarihi, MeyveTuru meyveTuru, double siseHacmi, int siseAdedi, double birimFiyat){
        //urunun yapıcı metodunu çağırdık. miktarKg yukarı göndermek için çarpma
        super(urunAdi, siseAdedi* siseHacmi,girisTarihi);
        //bu sınıfta meyvesuyunun hangisi olduğunu tutmak için. enumlar kendi başına bir veri tipidir
        //hatasız nesne oluşturmak için set ile
        setMeyveTuru(meyveTuru);
        setSiseHacmi(siseHacmi);
        setSiseAdedi(siseAdedi);
        setBirimFiyat(birimFiyat);
    }

    //urundeki abstract metotları doldurma
    @Override
    //bilgi getiren metotlar get ile override edilir
    public String getUrunKategorisi(){
        return "Şişelenmiş Meyve Suyu";
    }

    @Override
    public double maliyetHesapla(){
        return siseAdedi* birimFiyat;
    }

    //depolanabilirden gelen metotları doldurma
    @Override
    public void stogaEkle(double miktar){
        if(miktar<=0){
            throw new IllegalArgumentException("Eklenecek miktar 0'dan büyük olmalı!");
        }
        if(getMiktarKg() +miktar >DEPO_KAPASITE){
            throw new IllegalArgumentException("Depo kapasitesi aşıldı!");
        }
        setMiktarKg(getMiktarKg()+miktar);
        //eklenen litreye göre sise adedini güncelleme
        //double'ı tam sayıya çevirdik yarım şişe olmasın diye
        this.siseAdedi=(int)(getMiktarKg()/siseHacmi);
    }

    @Override
    public void stoktanDus(double miktar) throws YetersizHammaddeException{
        if(!stokYeterliMi(miktar)){
            throw new YetersizHammaddeException("Depoda yeterli şişelenmiş meyve suyu yok!");
        }
        setMiktarKg(getMiktarKg()- miktar);
        //excliping açık dönüşüm double'ı int'e çevirme buçuk şişe olmasın diye
        this.siseAdedi=(int)(getMiktarKg()/siseHacmi);
    }

    @Override
    public boolean stokYeterliMi(double istenenMiktar){
        return  istenenMiktar>0 && getMiktarKg()>=istenenMiktar;
    }

    public MeyveTuru getMeyveTuru() {
        return meyveTuru;
    }

    public void setMeyveTuru(MeyveTuru meyveTuru){
        if(meyveTuru == null){
        throw new IllegalArgumentException("Meyve türü boş bırakılamaz!");
        }
        this.meyveTuru=meyveTuru;
    }

    public double getSiseHacmi(){
        return siseHacmi;
    }

    public void setSiseHacmi(double siseHacmi){
        if(siseHacmi<=0){
            throw new IllegalArgumentException("Şişe hacmi 0'dan büyük olmalıdır!");
        }
        this.siseHacmi=siseHacmi;
    }

    public int getSiseAdedi(){
        return siseAdedi;
    }

    public void setSiseAdedi(int siseAdedi){
        if(siseAdedi< 0){
            throw new IllegalArgumentException("Şişe adedi negatif olamaz!");
        }
        this.siseAdedi=siseAdedi;
    }

    public double getBirimFiyat(){
        return birimFiyat;
    }

    public void setBirimFiyat(double birimFiyat){
        if(birimFiyat< 0){
            throw new IllegalArgumentException("Birim fiyat negatif olamaz!");
        }
        this.birimFiyat= birimFiyat;
    }

    //urundeki metodu ezdikten sonra super ile çağırıp üzerine ekleme yapıyoruz
    @Override
    public String toString(){
        return  super.toString() + " Tür: "+ meyveTuru+ " Şişe adedi : "+ siseAdedi+ " adet";
    }



}
