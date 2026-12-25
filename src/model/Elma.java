package model;

import java.time.LocalDate;

public class Elma extends MeyveUrunu{
    private String elmaCinsi;

    public Elma(String elmaCinsi, double miktarKg, LocalDate girisTarihi, double sekerOrani){
        //meyveurunu nden superle alma ve raf örünü 20 gün yapar
        super(elmaCinsi + " Elma", miktarKg, girisTarihi, girisTarihi.plusDays(20), sekerOrani, 0.70);
        this.elmaCinsi=elmaCinsi;
    }

    //urundeki soyut stok değeri hesaplamayı elma için doldurma
    //elmanın kilosu 60tl
    @Override
    public double maliyetHesapla(){
        return getMiktarKg()* 60.0;
    }

    public String getElmaCinsi(){
        return elmaCinsi;
    }

    public void setElmaCinsi(String elmaCinsi){
        this.elmaCinsi=elmaCinsi;
    }

    @Override
    public String toString(){
        return super.toString()+ " Cinsi: "+ elmaCinsi;
    }



}
