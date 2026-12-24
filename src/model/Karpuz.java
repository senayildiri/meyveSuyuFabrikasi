package model;

import java.time.LocalDate;

public class Karpuz extends MeyveUrunu{
    private boolean cekirdeksizMi;

    public Karpuz(double miktarKg, LocalDate girisTarihi, double sekerOrani, boolean cekirdeksizMi){
        super("Karpuz", miktarKg, girisTarihi, girisTarihi.plusDays(7), sekerOrani, 0.80);
        this.cekirdeksizMi=cekirdeksizMi;
    }

    @Override
    public double maliyetHesapla(){
        return getMiktarKg()* 20;
    }

    public boolean isCekirdeksizMi(){
        return cekirdeksizMi;
    }

    public void setCekirdeksizMi(boolean cekirdeksizMi){
        this.cekirdeksizMi= cekirdeksizMi;
    }

    @Override
    public String toString(){
        return super.toString()+ " Çekirdeksiz mi: "+ (cekirdeksizMi? "Evet": "Hayır");
    }



}
