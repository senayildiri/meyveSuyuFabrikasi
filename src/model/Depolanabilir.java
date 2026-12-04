package model;

//Farklı pakette olduğu için import ederiz
import exception.YetersizHammaddeException;

//Java'da çoklu sınıf kalıtımı yoktur. Farklı kalıtım ağaçlarındaki sınıflara ortak "depolanabilme" yeteneği kazandırmak için interface kullandık.
// Birbirinden farklı ürün türlerine ortak depolanabilme yeteneği kazandırmak ve en az 3 zorunlu metot kuralını sağlamak için interface kullandık.

public interface Depolanabilir {
 //interface içindeki değişkenler otomatik sabit(public static final)olur
 double MAKS_DEPO_KAPASITESI=10000.0;

 //3 zorunlu metot
 void stogaEkle(double miktar);

 //Alt sınıfların özel hata fırlatabilmesi için throws
 void stoktanDus(double miktar)
         throws YetersizHammaddeException;

 boolean stokYeterliMi(double istenenMiktar);




}
