package service;

import model.UretimKaydi;
import java.util.*;
import java.util.stream.Collectors;

// Üretim geçmişini Map yapısında saklayan ve randıman yüzdesine göre sıralama işlemlerini yapan servis sınıfı.

public class UretimGecmisiServisi {

    //singleton sınıf için
    private static UretimGecmisiServisi instance;

    // İç içe koleksiyon: Anahtar = Meyve Adı, Değer = O meyvenin üretim kayıtları listesi
    private Map<String, List<UretimKaydi>> uretimGecmisi = new HashMap<>();

    // Dışarıdan new ile yeni nesne üretilmesini engeller (Singleton)
    private UretimGecmisiServisi() {
    }

    public static UretimGecmisiServisi getInstance() {
        if (instance == null) {
            instance = new UretimGecmisiServisi();
        }
        return instance;
    }

    // 1. Yeni üretim kaydını Map'e ekleme
    public void kayitEkle(UretimKaydi kayit) {
        String anahtar = kayit.getMeyveAdi();

        // Girilen meyve adı Map'te yoksa önce boş bir liste oluştur zaten varsa bir sey yapma
        uretimGecmisi.putIfAbsent(anahtar, new ArrayList<>());

        // Listeye yeni kaydı ekle
        uretimGecmisi.get(anahtar).add(kayit);
    }

    // 2. Tüm kayıtları tek bir listede toplayıp döndürme (yardımcı metot)
    public List<UretimKaydi> tumKayitlariGetir() {
        List<UretimKaydi> tumListe = new ArrayList<>();
        for (List<UretimKaydi> liste : uretimGecmisi.values()) {
            tumListe.addAll(liste);
        }
        return tumListe;
    }

    // 3. Comparator ile Randıman Yüzdesine Göre Sıralama (Büyükten küçüğe)
    public List<UretimKaydi> randimanaGoreSirala() {
        List<UretimKaydi> siraliListe = tumKayitlariGetir();

        // Anonim iç sınıf (Anonymous Inner Class) olarak Comparator kullanımı
        Comparator<UretimKaydi> randimanComparator = new Comparator<UretimKaydi>() {
            @Override
            public int compare(UretimKaydi k1, UretimKaydi k2) {
                // Büyükten küçüğe sıralamak için k2'yi önce yazıyoruz
                return Double.compare(k2.getRandimanYuzdesi(), k1.getRandimanYuzdesi());
            }
        };

        Collections.sort(siraliListe, randimanComparator);
        return siraliListe;
    }

    // 4. Belirli bir meyvenin geçmişini ekrana yazdırma
    public void gecmisiYazdir() {
        if (uretimGecmisi.isEmpty()) {
            System.out.println("Henüz üretim kaydı bulunmamaktadır.");
            return;
        }

        System.out.println("=== ÜRETİM GEÇMİŞİ (RANDIMANA GÖRE SIRALI) ===");
        for (UretimKaydi kayit : randimanaGoreSirala()) {
            System.out.println(kayit);
        }
    }

    public Map<String, List<UretimKaydi>> getUretimGecmisi() {
        return uretimGecmisi;
    }
    // Silme: kayitId ile eslesen uretim kaydini listeden siler
    public boolean kayitSil(int kayitId) {
        for (Map.Entry<String, List<UretimKaydi>> entry : uretimGecmisi.entrySet()) {
            List<UretimKaydi> liste = entry.getValue();
            for (int i = 0; i < liste.size(); i++) {
                if (liste.get(i).getKayitId() == kayitId) {
                    liste.remove(i);
                    if (liste.isEmpty()) {
                        uretimGecmisi.remove(entry.getKey());
                    }
                    return true;
                }
            }
        }
        return false;
    }
    // Arama: Belirli bir meyveye ait kayitlari dondurur (yoksa bos liste)
    public List<UretimKaydi> meyveKayitlariniGetir(String meyveAdi) {
        if (meyveAdi == null) {
            return new ArrayList<>();
        }
        List<UretimKaydi> kayitlar = uretimGecmisi.get(meyveAdi.trim());
        if (kayitlar == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(kayitlar);
    }

    //Lambda ve Stream ile verilen eşiğin altındaki kayıtları filtreler
    public List<UretimKaydi> dusukRandimanlariBul(double esik) {
        return tumKayitlariGetir().stream()
                .filter(k -> k.getRandimanYuzdesi() < esik)
                .collect(Collectors.toList());
    }

}