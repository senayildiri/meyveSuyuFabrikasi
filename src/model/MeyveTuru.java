package model;

//Fabrikada işlenen meyve çeşitlerini tutan Enum yapısı
//String kullanılsaydı "Elma", "elma" gibi yazım hataları veya sistemde olmayan meyve girişleri yapılabilirdi. Enum sistemi sadece fabrikanın
//işlediği 3 meyveyle sınırlandırır tek merkezde güvenli hale getirir

public enum MeyveTuru {
    //enum da new ile oluşturulmuyor direkt yazılıp alttaki yapıcı metoda gider
    ELMA("Elma"),

    PORTAKAL("Portakal"),

    KARPUZ("Karpuz");

    //enum sabitleri program boyunca değiştirilemez
    private final String turAdi;

    //enum dışarıdan new ile çağrılamaz her zaman private dir
    private MeyveTuru(String turAdi){
        this.turAdi =turAdi;
    }

    public String getTurAdi(){
        return turAdi;
    }

    //küçük harflerle yazması içi override
    @Override
    public String toString(){
        return turAdi;    }



}
