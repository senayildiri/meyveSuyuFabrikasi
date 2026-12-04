package model;

//Fabrikada işlenen meyve çeşitlerini ve her meyvenin standart su verim, fire ve raf ömrü oranlarını tutan Enum yapısı
//String kullansaydık "Elma", "elma" gibi yazım hataları veya sistemde olmayan meyve girişleri yapılabilirdi. Enum ile sistemi sadece fabrikamızın
//işlediği 3 meyveyle sınırlandırdık ve verim/fire oranlarını tek merkezde güvenli hale getirdik.

public enum MeyveTuru {
    //Sabitler görünen ad, su verim oranı, fire oranı, raf ömrü gün sayısı
    //enum da new ile oluşturulmuyor direkt yazılıp alttaki yapıcı metoda gider
    ELMA("Elma", 0.70, 0.30, 14),

    PORTAKAL("Portakal", 0.50, 0.50, 10),

    KARPUZ("Karpuz", 0.80, 0.20, 7);

    private final String gorunenAd;
    private final double suVerimOrani;
    private final double fireOrani;
    private final int rafOmruGun;

    //enum dışarıdan new ile çağrılamaz her zaman private dir
    private MeyveTuru(String gorunenAd, double suVerimOrani, double fireOrani, int rafOmruGun){
        this.gorunenAd=gorunenAd;
        this.suVerimOrani=suVerimOrani;
        this.fireOrani=fireOrani;
        this.rafOmruGun=rafOmruGun;
    }

    public String getGorunenAd(){
        return gorunenAd;
    }

    public double getSuVerimOrani(){
        return suVerimOrani;
    }

    public double getFireOrani(){
        return fireOrani;
    }

    public int getRafOmruGun(){
        return rafOmruGun;
    }

    //double dan int e excilipt(açık) dönüşüm
    @Override
    public String toString(){
        return gorunenAd + " (Verim: %" + (int) (suVerimOrani * 100) + ", Fire: %" + (int) (fireOrani * 100) + ")";    }



}
