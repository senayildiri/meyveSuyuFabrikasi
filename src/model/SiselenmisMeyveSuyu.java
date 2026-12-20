package model;

import exception.YetersizHammaddeException;

public class SiselenmisMeyveSuyu extends Urun implements Depolanabilir{
    private MeyveTuru meyveTuru;
    private double siseHacmi;
    private int siseAdedi;
    private double birimFİyat;

    public SiselenmisMeyveSuyu(MeyveTuru meyveTuru, double siseHacmi, int siseAdedi, double birimFİyat){
        //urunun yapıcı metodunu çağırdık. miktarKg yukarı göndermek için çarpma
        super(urunAdi, siseAdedi* siseHacmi,girisTarihi);
        //bu sınıfta meyvesuyunun hangisi olduğunu tutmak için. enumlar kendi başına bir veri tipidir
        //hatasız nesne oluşturmak için set ile
        setMeyveTuru(meyveTuru);
        setSiseHacmi(siseHacmi);
        setSiseAdedi(siseAdedi);
        setBirimFİyat(birimFİyat);
    }

    //urundeki abstract metortları doldurma
    @Override
    //bilgi getiren metotlar get ile override edilir
    public String getUrunKategorisi(){
        return "Şişelenmiş Meyve Suyu";
    }

    @Override
    public double maliyetHesapla(){
        return siseAdedi* birimFİyat;
    }

    //depolanabilirden gelen metotları doldurma
    @Override
    public void stogaEkle(double miktar){
        if(miktar<=0){
            throw new IllegalArgumentException("Eklenecek miktar 0'dan küçük olamaz!");
        }
        if(getMiktarKg() +miktar >DEPO_KAPASITE){
            throw new IllegalArgumentException("Depo kapasitesi aşıldı!");
        }
        setMiktarKg(getMiktarKg()+miktar);
        //eklenen litreye göre sise adedini güncelleme
        //
        this.siseAdedi=(int)(getMiktarKg()/siseHacmi);
    }

    @Override
    public void stoktanDus(double miktar) throws YetersizHammaddeException{
        if(!stokYeterliMi(miktar)){
            throw new YetersizHammaddeException("Depoda yeterli şişelenmiş meyve suyu yok!")
        }
    }











    public double getSiseHacmi(){
        return siseHacmi;
    }

    public void setSiseHacmi(double siseHacmi){
        this.siseHacmi=siseHacmi;
    }

    //urundeki metodu ezdikten sonra super ile çağırıp üzerine ekleme yapıyoruz
    @Override
    public String toString(){
        return "";
    }




}
