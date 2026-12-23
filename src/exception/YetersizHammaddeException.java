package exception;

//Depoda yeterli meyve olmadığında fırlatılan özel (checked(derleme zamanında kontrol edilen)(çok beklenen bir hata olduğu için)) hata sınıfıdır.

//Exception java.lang paketinden gelir
public class YetersizHammaddeException extends Exception {
    //Yapıcı metot (Constructor): Hata mesajını alır
    public YetersizHammaddeException(String mesaj) {
        //super(mesaj) ile hata mesajını üst sınıf olan Java'nın Exception sınıfına gönderilir
        //mesaj meyveUrunu ve siselenmisden gelir gelir
        super(mesaj);
    }



}
