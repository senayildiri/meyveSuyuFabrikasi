package util;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//Verileri .txt dosyasına kaydetmek ve dosyadan okumak için yardımcı sınıf
public class DosyaYoneticisi {
    //File.separator dosya yolunu işletim sistemine uygun şekilde oluşturur
    private static final String VARSAYILAN_DOSYA_YOLU= "data"+ File.separator+ "stok_kayitlari.txt";

    //Verilen listeyi dosyaya yazar uzerineEkle true ise eskinin sonuna ekler
    public static void dosyayaYaz(List<String> satirlar, boolean uzerineEkle){
        dosyaKlasorunuHazirla(VARSAYILAN_DOSYA_YOLU);

        //try-with resources blok bitince yazıcı otomatik kapanır, finally bloğuna gerek kalmaz
        try(BufferedWriter yazici= new BufferedWriter(new FileWriter(VARSAYILAN_DOSYA_YOLU, uzerineEkle))){
            for(String satir: satirlar){
                yazici.write(satir);
                //bir alt satıra geçer
                yazici.newLine();
            }
            System.out.println("Veriler dosyaya kaydedildi: "+ VARSAYILAN_DOSYA_YOLU);
        }catch(IOException e){
            System.out.println("Dosya yazılırken hata oluştu: "+ e.getMessage());
        }
    }

    //Dosyadaki tüm satırları okur ve List<String> olarak döndürür
    public static List<String> dosyadanOku(){
        List<String> okunanSatirlar= new ArrayList<>();
        File dosya= new File(VARSAYILAN_DOSYA_YOLU);

        //Dosya oluşturulmamışsa hata vermeden boş liste döndürür
        if(!dosya.exists()){
            System.out.println("Kayıt dosyası bulunamadı, yeni liste başlatılıyor");
            return okunanSatirlar;
        }

        //try-with resources Scanner işi bitince dosyayı otomatik kapatır
        try(Scanner okuyucu= new Scanner(dosya)){
            while(okuyucu.hasNextLine()){
                okunanSatirlar.add(okuyucu.nextLine());
            }
        }catch(IOException e){
            System.out.println("Dosyadan okunurken hata oluştu: "+ e.getMessage());
        }
        return okunanSatirlar;
    }

    //data klasörü yoksa oluşturulur yoksa FileWriter klasör yok hatası verirdi
    private static void dosyaKlasorunuHazirla(String dosyaYolu){
        File dosya= new File(dosyaYolu);
        File ustKlasor= dosya.getParentFile();
        if(ustKlasor !=null && !ustKlasor.exists()){
            //make directories klasörleri oluştur
            ustKlasor.mkdirs();
        }
    }



}
