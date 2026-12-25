package app;

import exception.*;
import model.*;
import service.*;
import util.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

// Meyve suyu fabrikası konsol menüsünü ve tüm işlemleri yöneten ana sınıf
public class Main {

    private static Scanner sc = new Scanner(System.in);
    private static final DateTimeFormatter TARIH_FORMATI = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private static final short MIN_RANDIMAN = 75;
    private static final long BASLANGIC_MS = System.currentTimeMillis();

    private static List<MeyveUrunu> meyveler = new ArrayList<>();
    private static List<SiselenmisMeyveSuyu> siseler = new ArrayList<>();
    private static Set<Urun> urunSeti = new HashSet<>();

    private static StokKutu<MeyveUrunu> depoKutusu = new StokKutu<>("Yaş Meyve Deposu", meyveler);
    private static UretimGecmisiServisi gecmis = new UretimGecmisiServisi();
    private static Kullanici aktifKullanici;

    // Program buradan başlar
    public static void main(String[] args) {
        dosyadanYukle();

        Yardimci.bilgiYaz("Meyve Suyu Üretim Tesisi");
        aktifKullanici = girisYap();
        if (aktifKullanici == null) {
            Yardimci.uyariYaz("Giriş yapılamadı, kapatılıyor.");
            return;
        }
        Yardimci.basariYaz("Hoş geldiniz! " + aktifKullanici.yetkiOzeti());

        int secim;
        do {
            menuYazdir();
            secim = menuSecimOku();

            switch (secim) {
                case 1:
                    meyveEkle();
                    break;
                case 2:
                    uretimYap();
                    break;
                case 3:
                    depoListele();
                    break;
                case 4:
                    stokEkle();
                    break;
                case 5:
                    meyveSil();
                    break;
                case 6:
                    meyveAra();
                    break;
                case 7:
                    gecmis.gecmisiYazdir();
                    break;
                case 8:
                    sktKontrolEt();
                    break;
                case 9:
                    hatSimulasyonu();
                    break;
                case 10:
                    vardiyaVeOzet();
                    break;
                case 0:
                    dosyayaKaydet();
                    Yardimci.basariYaz("Kaydedildi, çıkılıyor.");
                    break;
                default:
                    Yardimci.uyariYaz("0 ile 10 arasında bir sayı girin.");
                    break;
            }
        } while (secim != 0);

        sc.close();
    }

    // Kullanıcı rolünü seçip şifre kontrolü yapar
    private static Kullanici girisYap() {
        Kullanici muhendis = new Muhendis("Ahmet Yılmaz", "muhendis", "12345", "Sabah", "Üretim", (byte) 6, "Gıda Mühendisliği");
        Kullanici isci = new Isci("Mehmet Demir", "isci", "54321", "Akşam", "Dolum", (byte) 3, "HAT-1");

        System.out.println("1 - Mühendis (şifre: 12345)");
        System.out.println("2 - İşçi (şifre: 54321)");
        int rol = intOku("Rol (çıkış 0): ", 0, 2);
        if (rol == 0) {
            return null;
        }

        Kullanici secilen;
        if (rol == 1) {
            secilen = muhendis;
        } else {
            secilen = isci;
        }

        System.out.print("Şifre: ");
        String sifre = sc.nextLine().trim();
        if (!secilen.girisDogrula(sifre)) {
            Yardimci.hataYaz("Şifre yanlış!");
            return null;
        }
        return secilen;
    }

    // Ana menüyü ekrana yazar
    private static void menuYazdir() {
        System.out.println("\n" + Yardimci.MAVI + "--- ANA MENÜ ---" + Yardimci.SIFIRLA);
        System.out.println("1  - Yaş meyve ekle");
        System.out.println("2  - Üretim yap ve randıman hesapla");
        System.out.println("3  - Depoyu listele / sırala");
        System.out.println("4  - Mevcut meyveye stok ekle");
        System.out.println("5  - Meyve kaydı sil");
        System.out.println("6  - Meyve ara");
        System.out.println("7  - Üretim geçmişi");
        System.out.println("8  - SKT kontrolü yap");
        System.out.println("9  - Eş zamanlı üretim simülasyonu");
        System.out.println("10 - Vardiya tablosu ve özet");
        System.out.println("0  - Kaydet ve çık");
    }

    // Menü seçimini alır, harf girilirse çökmeyi önler
    private static int menuSecimOku() {
        while (true) {
            System.out.print("Seçim: ");
            try {
                int s = sc.nextInt();
                sc.nextLine();
                return s;
            } catch (InputMismatchException e) {
                sc.nextLine();
                Yardimci.hataYaz("Lütfen sayı girin.");
            }
        }
    }

    // 1 - Depoya yeni meyve ekler
    private static void meyveEkle() {
        try {
            MeyveTuru tur = turSec();
            double kg = doubleOku("Miktar (kg): ", 0.1, Depolanabilir.DEPO_KAPASITE);
            double seker = doubleOku("Şeker oranı (4-100): ");
            LocalDate tarih = tarihOku("Giriş tarihi (gg.AA.yyyy, bugün için boş bırak): ");

            MeyveUrunu yeni;
            if (tur == MeyveTuru.ELMA) {
                System.out.print("Elma cinsi: ");
                String cins = sc.nextLine().trim();
                if (cins.isEmpty()) {
                    cins = "Standart";
                }
                yeni = new Elma(cins, kg, tarih, seker);
            } else if (tur == MeyveTuru.PORTAKAL) {
                yeni = new Portakal(kg, tarih, seker, evetHayir("Sıkmalık mı? (E/H): "));
            } else {
                yeni = new Karpuz(kg, tarih, seker, evetHayir("Çekirdeksiz mi? (E/H): "));
            }

            depoKutusu.urunEkle(yeni);
            urunSeti.add(yeni);
            Yardimci.basariYaz("Eklendi: " + yeni);
            Yardimci.bilgiYaz("SKT: " + yeni.getSonKullanmaTarihi().format(TARIH_FORMATI));
            dosyayaKaydet();
        } catch (GecersizUretimException e) {
            Yardimci.hataYaz(e.getMessage());
        } catch (Exception e) {
            Yardimci.hataYaz("Kayıt sırasında hata: " + e.getMessage());
        }
    }

    // 2 - Meyve sıkar, teorik/fire ve randıman hesaplayıp şişe stoğuna ekler
    private static void uretimYap() {
        if (meyveler.isEmpty()) {
            Yardimci.uyariYaz("Depoda meyve yok.");
            return;
        }

        meyveListele(meyveler, true);
        int id = intOku("İşlenecek meyve ID: ");
        MeyveUrunu secilen = meyveBul(id);
        if (secilen == null) {
            Yardimci.hataYaz("Bu ID bulunamadı.");
            return;
        }

        try {
            double kg = doubleOku("İşlenecek miktar (kg): ");
            if (kg <= 0) {
                throw new GecersizUretimException("Miktar 0'dan büyük olmalı!");
            }

            Depolanabilir depo = secilen;
            Hesaplanabilir hesap = secilen;

            // Gerçek çıktıyı sormadan önce stok yetiyor mu bakılır
            if (!depo.stokYeterliMi(kg)) {
                stokDus(depo, kg);
            }

            double teorik = hesap.teorikSuHesapla(kg);
            double fire = hesap.fireHesapla(kg);
            System.out.println("Teorik su: " + String.format("%.2f", teorik) + " L | Fire: " + String.format("%.2f", fire) + " kg");

            double gercek = doubleOku("Çıkan meyve suyu (L): ");
            double randiman = hesap.verimHesapla(teorik, gercek);

            MeyveTuru tur = turBul(secilen);
            UretimKaydi kayit = new UretimKaydi(tur.getTurAdi(), kg, teorik, fire, gercek, randiman);

            stokDus(depo, kg);
            gecmis.kayitEkle(kayit);
            if (gercek > 0) {
                siseGuncelle(tur, gercek);
            }

            if (aktifKullanici instanceof Muhendis) {
                Muhendis m = (Muhendis) aktifKullanici;
                if (m.islemYetkisiVarMi("URETIM ONAY")) {
                    m.baslatmaOnayiVer();
                }
            } else if (aktifKullanici instanceof Isci) {
                Isci i = (Isci) aktifKullanici;
                if (i.islemYetkisiVarMi("HAT BASLAT")) {
                    i.goreveBasla();
                }
            }

            if (randiman >= MIN_RANDIMAN) {
                Yardimci.basariYaz(kayit.toString());
            } else {
                Yardimci.uyariYaz("Randıman düşük! " + kayit);
            }
            dosyayaKaydet();
        } catch (YetersizHammaddeException e) {
            Yardimci.hataYaz(e.getMessage());
        } catch (GecersizUretimException e) {
            Yardimci.hataYaz(e.getMessage());
        } catch (Exception e) {
            Yardimci.hataYaz("Üretimde hata oluştu: " + e.getMessage());
        } finally {
            Yardimci.bilgiYaz("Üretim işlemi sonlandı.");
        }
    }

    // Checked hatayı çağıran metoda iletir
    private static void stokDus(Depolanabilir urun, double miktar) throws YetersizHammaddeException {
        urun.stoktanDus(miktar);
    }

    // Şişelenmiş ürün stoğunu ekler veya günceller
    private static void siseGuncelle(MeyveTuru tur, double litre) {
        double fiyat = 35.0;
        if (tur == MeyveTuru.ELMA) {
            fiyat = 45.0;
        } else if (tur == MeyveTuru.PORTAKAL) {
            fiyat = 50.0;
        }

        int sira = -1;
        for (int i = 0; i < siseler.size(); i++) {
            if (siseler.get(i).getMeyveTuru() == tur) {
                sira = i;
                break;
            }
        }

        if (sira >= 0) {
            SiselenmisMeyveSuyu mevcut = siseler.get(sira);
            mevcut.stogaEkle(litre);
            siseler.set(sira, mevcut);
        } else {
            int adet = (int) litre;
            SiselenmisMeyveSuyu yeniSise = new SiselenmisMeyveSuyu(tur.getTurAdi() + " Suyu", LocalDate.now(), tur, 1.0, adet, fiyat);
            siseler.add(yeniSise);
            urunSeti.add(yeniSise);
        }
    }

    // 3 - Depoyu seçilen sıraya göre veya tüm ürünler olarak listeler
    private static void depoListele() {
        System.out.println("1 - SKT'ye göre");
        System.out.println("2 - Miktara göre");
        System.out.println("3 - Tüm depo (meyve ve şişe)");
        int secim = intOku("Seçim: ", 1, 3);

        if (secim == 1) {
            List<MeyveUrunu> sirali = new ArrayList<>(meyveler);
            Collections.sort(sirali);
            meyveListele(sirali);
        } else if (secim == 2) {
            List<MeyveUrunu> sirali = new ArrayList<>(meyveler);
            // Miktara göre büyükten küçüğe sıralama
            Collections.sort(sirali, new Comparator<MeyveUrunu>() {
                @Override
                public int compare(MeyveUrunu m1, MeyveUrunu m2) {
                    return Double.compare(m2.getMiktarKg(), m1.getMiktarKg());
                }
            });
            meyveListele(sirali);
        } else {
            tumDepoYazdir();
        }
    }

    // Meyveleri ve şişeleri tek listede yazdırır
    private static void tumDepoYazdir() {
        List<Urun> hepsi = new ArrayList<>();
        hepsi.addAll(meyveler);
        hepsi.addAll(siseler);

        for (Urun u : hepsi) {
            String ek = "-";
            if (u instanceof Elma) {
                ek = "Cins: " + ((Elma) u).getElmaCinsi();
            } else if (u instanceof Portakal) {
                ek = ((Portakal) u).isSikmalikMi() ? "Sıkmalık" : "Yemeklik";
            } else if (u instanceof Karpuz) {
                ek = ((Karpuz) u).isCekirdeksizMi() ? "Çekirdeksiz" : "Çekirdekli";
            } else if (u instanceof SiselenmisMeyveSuyu) {
                ek = ((SiselenmisMeyveSuyu) u).getSiseAdedi() + " şişe";
            }
            System.out.println("[" + u.getUrunKategorisi() + "] " + u + " | Değer: " + String.format("%.2f", u.maliyetHesapla()) + " TL | " + ek);
        }

        System.out.println("--- " + depoKutusu.getKutuAdi() + " ---");
        StokKutu.listeOzetiYazdir(hepsi);
        MeyveUrunu ilk = StokKutu.ilkElemaniGetir(meyveler);
        if (ilk != null) {
            System.out.println("İlk meyve: " + ilk.getUrunAdi());
        }
        StokKutu.elemanlariYazdir(siseler);
        System.out.println("Benzersiz ürün sayısı: " + urunSeti.size());
    }

    // 4 - Seçilen meyvenin stoğunu artırır
    private static void stokEkle() {
        if (meyveler.isEmpty()) {
            Yardimci.uyariYaz("Depo boş.");
            return;
        }
        meyveListele(meyveler);
        int id = intOku("Stok eklenecek meyve ID: ");

        for (int i = 0; i < meyveler.size(); i++) {
            MeyveUrunu m = meyveler.get(i);
            if (m.getUrunId() == id) {
                try {
                    m.stogaEkle(doubleOku("Eklenecek miktar (kg): "));
                    meyveler.set(i, m);
                    Yardimci.basariYaz("Güncellendi: " + m);
                    dosyayaKaydet();
                } catch (IllegalArgumentException e) {
                    Yardimci.hataYaz(e.getMessage());
                }
                return;
            }
        }
        Yardimci.hataYaz("ID bulunamadı.");
    }

    // 5 - ID ile meyve siler
    private static void meyveSil() {
        if (meyveler.isEmpty()) {
            Yardimci.uyariYaz("Depo boş.");
            return;
        }
        meyveListele(meyveler);
        MeyveUrunu m = meyveBul(intOku("Silinecek meyve ID: "));
        if (m != null) {
            depoKutusu.urunCikar(m);
            urunSeti.remove(m);
            Yardimci.basariYaz("Silindi: " + m.getUrunAdi());
            dosyayaKaydet();
        } else {
            Yardimci.hataYaz("ID bulunamadı.");
        }
    }

    // 6 - İsimle depoda meyve arar
    private static void meyveAra() {
        if (meyveler.isEmpty()) {
            Yardimci.uyariYaz("Depo boş.");
            return;
        }
        System.out.print("Aranan meyve adı: ");
        String aranan = sc.nextLine().trim().toLowerCase();
        boolean bulundu = false;

        for (MeyveUrunu m : meyveler) {
            if (!m.getUrunAdi().toLowerCase().contains(aranan) && !m.getUrunAdi().equalsIgnoreCase(aranan)) {
                continue;
            }
            System.out.println("- " + m + " | Kayıtlı: " + (urunSeti.contains(m) ? "Evet" : "Hayır"));
            bulundu = true;
        }
        if (!bulundu) {
            Yardimci.uyariYaz("Eşleşen meyve yok.");
        }
    }

    // 8 - SKT kontrol thread'ini çalıştırıp bitmesini bekler
    private static void sktKontrolEt() {
        if (meyveler.isEmpty()) {
            Yardimci.uyariYaz("Depo boş.");
            return;
        }
        SktKontrolThread th = new SktKontrolThread(new ArrayList<>(meyveler));
        th.start();
        try {
            th.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Yardimci.hataYaz("Kontrol yarıda kesildi.");
        }

        LocalDate sinir = LocalDate.now().plusDays(3);
        int taze = 0;
        for (MeyveUrunu m : meyveler) {
            if (m.getSonKullanmaTarihi().isAfter(sinir)) {
                taze++;
            }
        }
        Yardimci.bilgiYaz("Taze kalan meyve sayısı: " + taze);
    }

    // 9 - İki üretim hattını eş zamanlı çalıştırır
    private static void hatSimulasyonu() {
        UretimThread.sayaclariSifirla();
        Thread h1 = new Thread(new UretimThread("Hat-1 (Elma)", "Elma", 120.0));
        Thread h2 = new Thread(new UretimThread("Hat-2 (Portakal)", "Portakal", 85.0));

        h1.start();
        h2.start();
        try {
            h1.join();
            h2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Yardimci.hataYaz("Simülasyon kesildi.");
        }
        Yardimci.basariYaz("Toplam işlenen: " + UretimThread.getToplamIslenenKg() + " kg | İşlem: " + UretimThread.getTamamlananIslemSayisi());
    }

    // 10 - Vardiya tablosunu ve genel fabrika özetini yazar
    private static void vardiyaVeOzet() {
        Yardimci.vardiyaRaporuYazdir();

        int toplamSise = 0;
        for (SiselenmisMeyveSuyu s : siseler) {
            toplamSise += s.getSiseAdedi();
        }
        double siseOndalik = toplamSise; // implicit dönüşüm
        System.out.println("Toplam şişe: " + (int) siseOndalik + " (" + (toplamSise / 6) + " koli, " + (toplamSise % 6) + " kalan)");

        List<UretimKaydi> kayitlar = gecmis.tumKayitlariGetir();
        if (!kayitlar.isEmpty()) {
            double toplam = 0.0;
            for (UretimKaydi k : kayitlar) {
                toplam += k.getRandimanYuzdesi();
            }
            float ortalama = (float) (toplam / kayitlar.size()); // explicit dönüşüm
            System.out.println("Ortalama randıman: %" + String.format("%.1f", ortalama));
        }

        long sureSn = (System.currentTimeMillis() - BASLANGIC_MS) / 1000L;
        System.out.println("Toplam ürün: " + Urun.getToplamUrunSayisi() + " | Kullanıcı: " + Kullanici.getKullaniciSayisi() + " | Süre: " + sureSn + " sn");
    }

    // Tüm verileri ';' ile ayırıp txt dosyasına yazar
    private static void dosyayaKaydet() {
        List<String> satirlar = new ArrayList<>();
        for (MeyveUrunu m : meyveler) {
            if (m instanceof Elma) {
                Elma e = (Elma) m;
                satirlar.add("MEYVE;ELMA;" + e.getElmaCinsi().replace(";", ",") + ";" + e.getMiktarKg() + ";" + e.getGirisTarihi() + ";" + e.getSekerOrani() + ";false");
            } else if (m instanceof Portakal) {
                Portakal p = (Portakal) m;
                satirlar.add("MEYVE;PORTAKAL;Portakal;" + p.getMiktarKg() + ";" + p.getGirisTarihi() + ";" + p.getSekerOrani() + ";" + p.isSikmalikMi());
            } else if (m instanceof Karpuz) {
                Karpuz k = (Karpuz) m;
                satirlar.add("MEYVE;KARPUZ;Karpuz;" + k.getMiktarKg() + ";" + k.getGirisTarihi() + ";" + k.getSekerOrani() + ";" + k.isCekirdeksizMi());
            }
        }
        for (SiselenmisMeyveSuyu s : siseler) {
            satirlar.add("SISE;" + s.getUrunAdi().replace(";", ",") + ";" + s.getGirisTarihi() + ";" + s.getMeyveTuru().name() + ";" + s.getSiseHacmi() + ";" + s.getSiseAdedi() + ";" + s.getBirimFiyat());
        }
        for (UretimKaydi k : gecmis.tumKayitlariGetir()) {
            satirlar.add("KAYIT;" + k.getMeyveAdi().replace(";", ",") + ";" + k.getIslenenKg() + ";" + k.getTeorikLitre() + ";" + k.getFireKg() + ";" + k.getGercekLitre() + ";" + k.getRandimanYuzdesi());
        }
        DosyaYoneticisi.dosyayaYaz(satirlar, false);
    }

    // Açılışta dosyadan okur, dosya boşsa örnek veri ekler
    private static void dosyadanYukle() {
        List<String> satirlar = DosyaYoneticisi.dosyadanOku();
        if (satirlar.isEmpty()) {
            MeyveUrunu elma = new Elma("Amasya", 500.0, LocalDate.now().minusDays(2), 12.5);
            MeyveUrunu portakal = new Portakal(300.0, LocalDate.now().minusDays(15), 10.5, true);
            depoKutusu.urunEkle(elma);
            depoKutusu.urunEkle(portakal);
            urunSeti.add(elma);
            urunSeti.add(portakal);
            dosyayaKaydet();
            return;
        }

        for (String satir : satirlar) {
            if (satir == null || satir.trim().isEmpty()) {
                continue;
            }
            String[] p = satir.split(";");
            try {
                if (satir.startsWith("MEYVE;") && p.length >= 7) {
                    double kg = Double.parseDouble(p[3]);
                    LocalDate tarih = LocalDate.parse(p[4]);
                    double seker = Double.parseDouble(p[5]);
                    boolean ozellik = Boolean.parseBoolean(p[6]);

                    MeyveUrunu m;
                    if (p[1].equalsIgnoreCase("ELMA")) {
                        m = new Elma(p[2], kg, tarih, seker);
                    } else if (p[1].equalsIgnoreCase("PORTAKAL")) {
                        m = new Portakal(kg, tarih, seker, ozellik);
                    } else {
                        m = new Karpuz(kg, tarih, seker, ozellik);
                    }
                    depoKutusu.urunEkle(m);
                    urunSeti.add(m);
                } else if (satir.startsWith("SISE;") && p.length >= 7) {
                    MeyveTuru tur = MeyveTuru.valueOf(p[3].trim().toUpperCase());
                    SiselenmisMeyveSuyu s = new SiselenmisMeyveSuyu(p[1], LocalDate.parse(p[2]), tur, Double.parseDouble(p[4]), Integer.parseInt(p[5]), Double.parseDouble(p[6]));
                    siseler.add(s);
                    urunSeti.add(s);
                } else if (satir.startsWith("KAYIT;") && p.length >= 7) {
                    gecmis.kayitEkle(new UretimKaydi(p[1], Double.parseDouble(p[2]), Double.parseDouble(p[3]), Double.parseDouble(p[4]), Double.parseDouble(p[5]), Double.parseDouble(p[6])));
                }
            } catch (NumberFormatException | DateTimeParseException | IllegalArgumentException | GecersizUretimException e) {
                Yardimci.uyariYaz("Hatalı satır atlandı: " + satir);
            }
        }
    }

    // Meyve türü seçtirir
    private static MeyveTuru turSec() {
        MeyveTuru[] turler = MeyveTuru.values();
        for (int i = 0; i < turler.length; i++) {
            System.out.println((i + 1) + " - " + turler[i].getTurAdi());
        }
        return turler[intOku("Meyve türü: ", 1, turler.length) - 1];
    }

    // Nesneye göre enum karşılığını bulur
    private static MeyveTuru turBul(MeyveUrunu m) {
        if (m instanceof Elma) {
            return MeyveTuru.ELMA;
        } else if (m instanceof Portakal) {
            return MeyveTuru.PORTAKAL;
        }
        return MeyveTuru.KARPUZ;
    }

    // ID'ye göre depodan meyve döndürür
    private static MeyveUrunu meyveBul(int id) {
        for (MeyveUrunu m : meyveler) {
            if (m.getUrunId() == id) {
                return m;
            }
        }
        return null;
    }

    // Meyve listesini ekrana yazar (overload)
    private static void meyveListele(List<MeyveUrunu> liste) {
        meyveListele(liste, false);
    }

    private static void meyveListele(List<MeyveUrunu> liste, boolean maliyetGoster) {
        if (liste.isEmpty()) {
            Yardimci.uyariYaz("Liste boş.");
            return;
        }
        for (MeyveUrunu m : liste) {
            if (maliyetGoster) {
                System.out.println("- " + m + " | Değer: " + String.format("%.2f", m.maliyetHesapla()) + " TL");
            } else {
                System.out.println("- " + m);
            }
        }
    }

    // Tam sayı okuma metotları (overload)
    private static int intOku(String mesaj) {
        while (true) {
            System.out.print(mesaj);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                Yardimci.hataYaz("Geçerli bir tam sayı girin.");
            }
        }
    }

    private static int intOku(String mesaj, int min, int max) {
        while (true) {
            int deger = intOku(mesaj);
            if (deger >= min && deger <= max) {
                return deger;
            }
            Yardimci.uyariYaz(min + " ile " + max + " arasında girin.");
        }
    }

    // Ondalıklı sayı okuma metotları (overload)
    private static double doubleOku(String mesaj) {
        while (true) {
            System.out.print(mesaj);
            try {
                return Double.parseDouble(sc.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                Yardimci.hataYaz("Geçerli bir sayı girin.");
            }
        }
    }

    private static double doubleOku(String mesaj, double min, double max) {
        while (true) {
            double deger = doubleOku(mesaj);
            if (deger >= min && deger <= max) {
                return deger;
            }
            Yardimci.uyariYaz(min + " ile " + max + " arasında girin.");
        }
    }

    // E/H cevabını boolean olarak döndürür
    private static boolean evetHayir(String mesaj) {
        while (true) {
            System.out.print(mesaj);
            String cevap = sc.nextLine().trim();
            if (!cevap.isEmpty()) {
                char harf = Character.toUpperCase(cevap.charAt(0));
                if (harf == 'E') {
                    return true;
                }
                if (harf == 'H') {
                    return false;
                }
            }
            Yardimci.uyariYaz("E veya H girin.");
        }
    }

    // Tarihi gg.AA.yyyy biçiminde okur
    private static LocalDate tarihOku(String mesaj) {
        while (true) {
            System.out.print(mesaj);
            String yazi = sc.nextLine().trim();
            if (yazi.isEmpty()) {
                return LocalDate.now();
            }
            try {
                return LocalDate.parse(yazi, TARIH_FORMATI);
            } catch (DateTimeParseException e) {
                Yardimci.hataYaz("Format hatalı! Örnek: 24.12.2026");
            }
        }
    }
}