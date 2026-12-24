package service;

import model.Depolanabilir;
import java.util.List;

//Sınırlı tip parametresi sadece depolanabilir arayüzünü uygulayan sınıflar girebilir bir kutuda tutar
public class StokKutu<T extends Depolanabilir> {
    private String kutuAdi;
    //kutunun içindeki ürünleri tutan liste
    private List<T> icerik;

    public StokKutu(String kutuAdi, List<T> icerik){
        this.kutuAdi=kutuAdi;
        this.icerik=icerik;
    }

    public String getKutuAdi(){
        return kutuAdi;
    }

    public List<T> getIcerik(){
        return icerik;
    }

    //kutuya yeni ürün ekleme
    public void urunEkle(T urun){
        if(urun ==null){
            throw new IllegalArgumentException("Eklenecek ürün boş olamaz!");
        }
        icerik.add(urun);
    }

    //kutudan ürün çıkarma başarılıysa true döner
    public boolean urunCikar(T urun){
        return icerik.remove(urun);
    }

    //varsayılan default erişim belirteci sadece paket içinden çağırılabilir
    String kutuBilgisiAl(){
        return kutuAdi +" (" +icerik.size() +" ürün var)";
    }

    //generic metotlar
    //List<iç> in içindeki fark etmeksizin listenin ilk elemanını döndürür(mesela skt bakmak için)
    public static <E> E ilkElemaniGetir(List<E> liste){
        if(liste==null || liste.isEmpty()){
            return null;
        }
        return liste.get(0);
    }

    //tip fark etmeksizin listedeki tüm elemanları yazdırır, doğrudan çağırmak için static
    public static <E> void elemanlariYazdir(List<E> liste){
        for(E eleman :liste){
            System.out.println("- "+ eleman);
        }
    }

    //Veri tipini bilmemize gerek kalmadan (sadece okuyup sayma) özetini ekrana basma
    public static void listeOzetiYazdir(List<?> liste){
        if(liste==null){
            System.out.println("Liste boş.");
            //retun ile çağıran yere geri dön, alt satıra geçmemesi için
            return;
        }
        System.out.println("Toplam kayıt sayısı: "+ liste.size());
    }











}
