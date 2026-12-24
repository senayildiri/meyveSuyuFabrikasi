package model;

// Uretimde kullanilan meyvelerin sivi, fire ve verim hesaplarini standartlastiran arayuz
public interface Hesaplanabilir {

    // Verilen meyve miktarindan (kg) teorik olarak kac litre meyve suyu cikacagini hesaplar
    double teorikSuHesapla(double islenecekKg);

    // Uretim sirasinda ortaya cikacak kabuk, cekirdek ve posa (fire) miktarini hesaplar
    double fireHesapla(double islenecekKg);

    // Beklenen teorik litre ile makineden cikan gercek litreyi kiyaslayip yuzde verimi bulur
    double verimHesapla(double teorikLitre, double gercekLitre);
}