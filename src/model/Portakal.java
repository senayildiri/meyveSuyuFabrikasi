package model;

import java.time.LocalDate;

public class Portakal extends MeyveUrunu{
    //sonradan sıkmalık hali değişemeyeceği için
    private final boolean sikmalikMi;

    public Portakal(double miktarKg, LocalDate girisTarihi, double sekerOrani, boolean sikmalikMi){
        super("Portakal", miktarKg, girisTarihi, girisTarihi.plusDays(14), sekerOrani, sikmalikMi ? 0.60 : 0.40);
        this.sikmalikMi=sikmalikMi;
    }

    @Override
    //kilosu 40tl
    public double maliyetHesapla(){
        return getMiktarKg()*40;
    }

    //true false döner  boolean da get yerine is ile sorulur
    public boolean isSikmalikMi(){
        return sikmalikMi;
    }

    @Override
    public String toString(){
        return super.toString()+ " Sıkmalık mı: "+ (sikmalikMi? "Evet": "Hayır");
    }


}
