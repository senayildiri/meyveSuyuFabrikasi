package util;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.foreign.ValueLayout;
import java.util.ArrayList;
import java.util.List;

//Verileri.txt dosyasına kaydetmek ve dosyadan okumak için yardımcı sınıf
public class DosyaYoneticisi {
    //Dosya yolunu işletim sistemine uygun şekilde oluşturur
    private static final String VARSAYILAN_DOSYA_YOLU= "data"+ File.separator+ "stok_kayitlari.txt";

    //Verilen listeyi dosyaya yazar uzerineEkle true ise eskinin sonuna ekler
    public static void dosyayaYaz(List<String> satirlar, boolean uzerineEkle){
        dosyaKlasorunuHazirla(VARSAYILAN_DOSYA_YOLU);

        //try-with reseources blok bitince otomatik kapanır
        try(BufferedWriter yazici= new BufferedWriter(new FileWriter(VARSAYILAN_DOSYA_YOLU, uzerineEkle))){
            for(String satir: satirlar){
                yazici.write(satir);
                //bir alt satıra geçer
                yazici.newLine();
            }
        }catch(IOException e){
            System.out.println("Veriler dosyaya kaydedildi: "+ VARSAYILAN_DOSYA_YOLU);
        }
    }

    //Dosyadaki tüm satırları okur ve List<String> olarak döndürür
    public static List<String> dosyadanOku(){
        List<String> okunanSatirlar= new ArrayList<>();
        File dosya= new File(VARSAYILAN_DOSYA_YOLU);

        //


        return okunanSatirlar;
    }














}
