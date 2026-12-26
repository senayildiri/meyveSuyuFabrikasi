package app;

import exception.GecersizUretimException;
import exception.YetersizHammaddeException;
import model.*;
import service.*;
import util.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;


// Meyve suyu fabrikasının konsol menüsünü çalıştıran ana sınıf
public class Main {

    private static Scanner sc = new Scanner(System.in);
    private static final DateTimeFormatter TARIH_FORMATI = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private static final short MIN_RANDIMAN = 75;
    private static final long BASLANGIC_ZAMANI = System.currentTimeMillis();

    private static List<MeyveUrunu> meyveler = new ArrayList<>();
    private static List<SiselenmisMeyveSuyu> siseler = new ArrayList<>();
    private static Set<Urun> urunSeti = new HashSet<>();

    // meyveler listesini tutan generic kutu (ekleme/silme meyveler listesine de yansır)
    private static StokKutu<MeyveUrunu> depoKutusu = new StokKutu<>("Yaş Meyve Deposu", meyveler);
    private static UretimGecmisiServisi gecmis = UretimGecmisiServisi.getInstance();
    private static List<Kullanici> kullanicilar = new ArrayList<>();
    private static Kullanici aktifKullanici;

    public static void main(String[] args) {
        kullanicilariHazirla();
        dosyadanYukle();

        Yardimci.bilgiYaz("Meyve Suyu Fabrikası Sistemi");
        aktifKullanici = girisYap();
        if (aktifKullanici == null) {
            return;
        }
        Yardimci.basariYaz("Hoş geldiniz! " + aktifKullanici.yetkiOzeti());

        int secim = -1;
        do {
            menuYazdir();
            System.out.print("Seçiminiz: ");
            try {
                secim = sc.nextInt();
                sc.nextLine(); // enter karakterini temizle
            } catch (InputMismatchException e) {
                sc.nextLine();
                Yardimci.hataYaz("Lütfen sadece sayı girin.");
                secim = -1;
                continue;
            }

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
                    sktKontrol();
                    break;
                case 9:
                    simulasyon();
                    break;
                case 10:
                    ozetGoster();
                    break;
                case 11:
                    personelListele();
                    break;
                case 12:
                    personelEkle();
                    break;
                case 0:
                    dosyayaKaydet();
                    Yardimci.basariYaz("Veriler kaydedildi. Çıkış yapıldı.");
                    break;
                default:
                    Yardimci.uyariYaz("0 ile 12 arasında bir sayı girin.");
                    break;
            }
        } while (secim != 0);

        sc.close();
    }

    // ---- GİRİŞ VE MENÜ ----

    private static Kullanici girisYap() {

        System.out.println("1 - Mühendis");
        System.out.println("2 - İşçi");
        int rol = intAl("Rol seçimi (çıkış 0): ", 0, 2);
        if (rol == 0) {
            return null;
        }

        Kullanici secilen = kullanicilar.get(rol - 1);
        System.out.print("Şifre: ");
        String sifre = sc.nextLine().trim();

        if (!secilen.girisDogrula(sifre)) {
            Yardimci.hataYaz("Şifre yanlış!");
            return null;
        }
        return secilen ;
    }

    private static void menuYazdir() {
        System.out.println("\n" + Yardimci.MAVI + "--- ANA MENÜ ---" + Yardimci.SIFIRLA);
        System.out.println("1  - Yaş meyve ekle");
        System.out.println("2  - Üretim yap ve randıman hesapla");
        System.out.println("3  - Depoyu listele / sırala");
        System.out.println("4  - Mevcut meyveye stok ekle");
        System.out.println("5  - Meyve kaydı sil");
        System.out.println("6  - Meyve ara");
        System.out.println("7  - Üretim geçmişi");
        System.out.println("8  - SKT kontrolü");
        System.out.println("9  - Eş zamanlı üretim simülasyonu");
        System.out.println("10 - Vardiya tablosu ve özet");
        System.out.println("11 - Personelleri listele");
        System.out.println("12 - Yeni personel ekle");
        System.out.println("0  - Kaydet ve çık");
    }

    // ---- 3. LİSTELEME VE SIRALAMA ----

    private static void depoListele() {
        System.out.println("1 - SKT'ye göre sırala");
        System.out.println("2 - Miktara göre sırala");
        System.out.println("3 - Tüm depo (meyve ve şişe)");
        int secim = intAl("Seçim: ", 1, 3);

        if (secim == 1) {
            List<MeyveUrunu> kopya = new ArrayList<>(meyveler);
            Collections.sort(kopya);
            meyveListele(kopya);
        } else if (secim == 2) {
            List<MeyveUrunu> kopya = new ArrayList<>(meyveler);
            Collections.sort(kopya, new Comparator<MeyveUrunu>() {
                @Override
                public int compare(MeyveUrunu m1, MeyveUrunu m2) {
                    return Double.compare(m2.getMiktarKg(), m1.getMiktarKg());
                }
            });
            meyveListele(kopya);
        } else {
            List<Urun> tumUrunler = new ArrayList<>();
            tumUrunler.addAll(meyveler);
            tumUrunler.addAll(siseler);

            for (Urun u : tumUrunler) {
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
                System.out.println("[" + u.getUrunKategorisi() + "] " + u
                        + " | Değer: " + u.maliyetHesapla() + " TL | " + ek);
            }

            System.out.println("--- " + depoKutusu.getKutuAdi() + " ---");
            StokKutu.listeOzetiYazdir(tumUrunler);
            MeyveUrunu ilk = StokKutu.ilkElemaniGetir(meyveler);
            if (ilk != null) {
                System.out.println("İlk meyve: " + ilk.getUrunAdi());
            }
            StokKutu.elemanlariYazdir(siseler);
            System.out.println("Benzersiz ürün (HashSet): " + urunSeti.size());
        }
    }

    //8, 9, 10. THREAD'LER VE ÖZET

    private static void simulasyon() {
        UretimThread.sayaclariSifirla();
        ExecutorService havuz = Executors.newFixedThreadPool(2);
        havuz.submit(new UretimThread("Hat-1 (Elma)", "Elma", 120.0));
        havuz.submit(new UretimThread("Hat-2 (Portakal)", "Portakal", 85.0));
        havuz.shutdown();
        try {
            havuz.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Yardimci.hataYaz("Simülasyon kesildi.");
        }
        Yardimci.basariYaz("Toplam işlenen: " + UretimThread.getToplamIslenenKg()
                + " kg | Tamamlanan işlem: " + UretimThread.getTamamlananIslemSayisi());
    }

    private static void ozetGoster() {
        Yardimci.vardiyaRaporuYazdir();

        int toplamSise = 0;
        for (SiselenmisMeyveSuyu s : siseler) {
            toplamSise += s.getSiseAdedi();
        }
        double siseDouble = toplamSise; // int -> double otomatik dönüşüm
        int koli = toplamSise / 6;
        int kalan = toplamSise % 6;
        System.out.println("Toplam şişe: " + (int) siseDouble + " (" + koli + " koli, " + kalan + " tek şişe)");

        List<UretimKaydi> kayitlar = gecmis.tumKayitlariGetir();
        if (!kayitlar.isEmpty()) {
            double toplam = 0;
            for (UretimKaydi k : kayitlar) {
                toplam += k.getRandimanYuzdesi();
            }
            float ortalama = (float) (toplam / kayitlar.size()); // explicit dönüşüm
            System.out.println("Ortalama randıman: %" + ortalama);
            List<UretimKaydi> dusukler = gecmis.dusukRandimanlariBul(MIN_RANDIMAN);
            System.out.println("Düşük randımanlı (<%" + MIN_RANDIMAN + ") kayıt sayısı: " + dusukler.size());
            for (UretimKaydi d : dusukler) {
                System.out.println("  - " + d);
            }
        }

        long gecenSaniye = (System.currentTimeMillis() - BASLANGIC_ZAMANI) / 1000;
        System.out.println("Toplam ürün: " + Urun.getToplamUrunSayisi()
                + " | Kullanıcı: " + Kullanici.getKullaniciSayisi()
                + " | Programın çalışma süresi: " + gecenSaniye + " sn");
    }



    // ---- KÜÇÜK YARDIMCI METOTLAR ----

    private static MeyveUrunu meyveBul(int id) {
        for (MeyveUrunu m : meyveler) {
            if (m.getUrunId() == id) {
                return m;
            }
        }
        return null;
    }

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
                System.out.println("- " + m + " | Değer: " + m.maliyetHesapla() + " TL");
            } else {
                System.out.println("- " + m);
            }
        }
    }
    private static void kullanicilariHazirla() {
        kullanicilar.add(new Muhendis("Nisa Gezer", "muhendis", "12345",
                "Sabah", "Üretim", (byte) 6, "Gıda Mühendisliği"));
        kullanicilar.add(new Isci("Arda Demir", "isci", "54321",
                "Akşam", "Dolum", (byte) 3, "HAT-1"));
    }
    // Tüm kullanıcıları ve mesai/saat bilgilerini listeler
    private static void personelListele() {
        System.out.println(Yardimci.MAVI + "--- PERSONEL LİSTESİ ---" + Yardimci.SIFIRLA);
        for (Kullanici k : kullanicilar) {
            System.out.println(k);
            System.out.println("   Yetki: " + k.yetkiOzeti());
            if (k instanceof FabrikaPersoneli) {
                FabrikaPersoneli p = (FabrikaPersoneli) k;
                String durum = p.isMesaiBasindaMi() ? "Mesaide" : "Mesai dışında";
                System.out.println("   Durum: " + durum + " | Çalışma saati: " + p.getCalismaSaati());
            }
        }
        System.out.println("Toplam kullanıcı: " + Kullanici.getKullaniciSayisi());
    }
    // Listeye yeni mühendis veya işçi ekler
    private static void personelEkle() {
        System.out.println("1 - Mühendis | 2 - İşçi");
        int rol = intAl("Tür: ", 1, 2);

        System.out.print("Ad soyad: ");
        String adSoyad = sc.nextLine().trim();
        System.out.print("Kullanıcı adı: ");
        String kAdi = sc.nextLine().trim();

        if (adSoyad.isEmpty() || kAdi.isEmpty()) {
            Yardimci.hataYaz("Ad soyad ve kullanıcı adı boş olamaz.");
            return;
        }

        for (Kullanici k : kullanicilar) {
            if (k.getKullaniciAdi().equalsIgnoreCase(kAdi)) {
                Yardimci.hataYaz("Bu kullanıcı adı zaten kayıtlı.");
                return;
            }
        }

        System.out.print("Şifre (en az 5 karakter): ");
        String sifre = sc.nextLine().trim();
        System.out.print("Vardiya (Sabah/Akşam/Gece): ");
        String vardiya = sc.nextLine().trim();
        System.out.print("Bölüm: ");
        String bolum = sc.nextLine().trim();
        byte deneyim = (byte) intAl("Deneyim yılı (0 - 60): ", 0, 60);

        try {
            Kullanici yeni;
            if (rol == 1) {
                System.out.print("Uzmanlık alanı: ");
                String uzmanlik = sc.nextLine().trim();
                yeni = new Muhendis(adSoyad, kAdi, sifre, vardiya, bolum, deneyim, uzmanlik);
            } else {
                System.out.print("Çalışma hattı (örn: HAT-2): ");
                String hat = sc.nextLine().trim();
                yeni = new Isci(adSoyad, kAdi, sifre, vardiya, bolum, deneyim, hat);
            }
            kullanicilar.add(yeni);
            Yardimci.basariYaz("Personel eklendi: " + yeni.getAdSoyad());
        } catch (IllegalArgumentException e) {
            Yardimci.hataYaz(e.getMessage());
        }
    }

    private static int intAl(String mesaj) {
        while (true) {
            System.out.print(mesaj);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                Yardimci.hataYaz("Geçerli bir tam sayı girin.");
            }
        }
    }

    private static int intAl(String mesaj, int min, int max) {
        while (true) {
            int sayi = intAl(mesaj);
            if (sayi >= min && sayi <= max) {
                return sayi;
            }
            Yardimci.uyariYaz(min + " ile " + max + " arasında bir sayı girin.");
        }
    }

    private static double doubleAl(String mesaj) {
        while (true) {
            System.out.print(mesaj);
            try {
                return Double.parseDouble(sc.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                Yardimci.hataYaz("Geçerli bir sayı girin.");
            }
        }
    }

    private static double doubleAl(String mesaj, double min) {
        while (true) {
            double sayi = doubleAl(mesaj);
            if (sayi >= min) {
                return sayi;
            }
            Yardimci.uyariYaz("En az " + min + " girmelisiniz.");
        }
    }

    private static boolean evetMi(String soru) {
        System.out.print(soru);
        String cevap = sc.nextLine().trim();
        if (cevap.isEmpty()) {
            return false;
        }
        char harf = Character.toUpperCase(cevap.charAt(0));
        return harf == 'E';
    }
}