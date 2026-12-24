package model;

// Uretimde kullanilan meyvelerin sivi, fire ve verim hesaplarini standartlastiran arayuz
public interface Hesaplanabilir {

    // Verilen meyve miktarindan teorik olarak kac litre meyve suyu cikacagini hesaplar
    double teorikSuHesapla(double islenecekKg);

    // Uretim sirasinda ortaya cikacak atık (fire) miktarini hesaplar
    double fireHesapla(double islenecekKg);

    // Beklenen litre ile makineden cikan gercek litreyi kiyaslayip yuzde verimi bulmak için
    double verimHesapla(double teorikLitre, double gercekLitre);
}