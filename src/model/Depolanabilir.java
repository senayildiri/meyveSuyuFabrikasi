package model;

//Farklı pakette olduğu için import ederiz
import exception.YetersizHammaddeException;

//Yaş meyve, şişelenmiş meyve suyu gibi şeyler depolanabilir

public interface Depolanabilir {
//depoda maksimum 20ton ürün bulunabilir
 double DEPO_KAPASITE=20000.0;

 //3 zorunlu metot
 void stogaEkle(double miktar);

 //Alt sınıfların özel hata fırlatabilmesi için throws
 void stoktanDus(double miktar)
         throws YetersizHammaddeException;

 boolean stokYeterliMi(double istenenMiktar);


}
