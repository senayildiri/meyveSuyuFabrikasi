//Sena
package exception;

//Depodaki meyve stoğundan daha fazla miktarda üretim yapılmak istendiğinde fırlatılan özel (checked(derleme zamanında
//kontrol edilen)(çok beklenen bir hata olduğu için)) hata sınıfıdır.

//Exception java.lang paketinden gelir
public class YetersizHammaddeException extends Exception {
    //Hata gerçekleştiği andaki bilgilerin sonradan değiştirilmemesi için değişkenleri final yaparız
    private final String urunAdi;
    private final double mevcutMiktar;
    private final double istenenMiktar;

    //Yapıcı metot (Constructor): Hata mesajını ve eksik stok detaylarını alır
    public YetersizHammaddeException(String mesaj, String urunAdi, double mevcutMiktar, double istenenMiktar) {
        //super(mesaj) ile hata mesajını üst sınıf olan Java'nın Exception sınıfına gönderilir
        //mesaj meyveUrunu sınıfından gelecek
        super(mesaj);
        this.urunAdi = urunAdi;
        this.mevcutMiktar = mevcutMiktar;
        this.istenenMiktar = istenenMiktar;
    }

    //Hata yakalandığında detayları ekrana yazdırabilmek için
    public String getUrunAdi(){
        return urunAdi;
    }

    public double getMevcutMiktar() {
        return mevcutMiktar;
    }

    public double getIstenenMiktar() {
        return istenenMiktar;
    }

    //Ne kadar hammadde eksik kaldığını hesaplar
    public double getEksikMiktar() {
        return istenenMiktar - mevcutMiktar;
    }





}
