package service;

import model.MeyveUrunu;
import java.time.LocalDate;
import java.util.List;

//Programın ana akışını durdurmadan arka planda meyvelerin skt'sini tarar
public class SktKontrolThread extends Thread{
    //Taranacak meyvelerin listesi
    private List<MeyveUrunu> meyveler;

    public SktKontrolThread(List<MeyveUrunu> meyveler){
        this.meyveler=meyveler;
    }

    //start metodu ile yeni bir thread de otomatik çalışan metot
    @Override
    public void run(){
        //LocalDate ile bugünün ve 3 gün sonrasının tarihini hesaplama(skt'nin yaklaştığını bildirmek için)
        LocalDate bugun= LocalDate.now();
        LocalDate ucGunSonra= bugun.plusDays(3);

        for(MeyveUrunu meyve: meyveler){
            try{
                //Taramanın arka planda adım adım ilerlediğini görmek için yarım saniye bekler
                Thread.sleep(500);
            }catch(InterruptedException e){
                //Thread uyurken dışarıdan kesilirse program çökmeden durur
                System.out.println("[SKT Kontrolü] Tarama yarıda kesildi.");
                return;
            }
            LocalDate skt= meyve.getSonKullanmaTarihi();

            //Skt geçmiş mi diye bakar, geçmemişse 3 gün içinde dolacak mı diye bakar
            if(skt.isBefore(bugun)){
                System.out.println("[UYARI! SKT GEÇMİŞ] "+ meyve.getUrunAdi()+ " (ID: "+ meyve.getUrunId()+ ")"+ " SKT: "+ skt);
            }else if(skt.isBefore(ucGunSonra)){
                System.out.println("[DİKKAT! YAKLAŞAN SKT] "+ meyve.getUrunAdi()+ " (ID: "+ meyve.getUrunId()+ ")"+ " SKT: "+ skt);
            }
        }
        System.out.println("[SKT kontrolü] Tarama başarıyla tamamlandı");
    }



}
