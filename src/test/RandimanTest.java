package test;

import model.Elma;
import model.Karpuz;
import model.Portakal;
import org.junit.Test;
import java.time.LocalDate;
import static org.junit.Assert.assertEquals;

//meyve sınıflarının teorik su ve fire hesaplarını kontrol eden JUnit testleri
public class RandimanTest {
    @Test
    public void elmaTeorikSuVeFireTesti(){
        Elma elma= new Elma("Amasya",100.0, LocalDate.now(), 12.0);

        //100 kg elma* 0.70 verim= 70 litre su, 30kg fire. assertEquals(beklenen, gercek, hataPayı) olarak alır
        //elle hesaplanıp beklenen ile metodun döndürdüğü eşit mi diye kontrol eder. 0.001 toleransı kabul eder
        assertEquals(70.0, elma.teorikSuHesapla(100.0), 0.001);
        assertEquals(30.0, elma.fireHesapla(100.0), 0.001);
    }

    @Test
    public void portakalSikmalikVeYemeklikTesti(){
        //sıkmalık %60 yemelik %40
        Portakal sikmalik= new Portakal(100.0, LocalDate.now(),10.0, true);
        Portakal yemelik= new Portakal(100.0, LocalDate.now(),10.0, false);

        assertEquals(60.0, sikmalik.teorikSuHesapla(100.0), 0.001);
        assertEquals(40.0, yemelik.teorikSuHesapla(100.0), 0.001);
    }

    @Test
    public void karpuzTeorikSuVeFireTesti(){
        Karpuz karpuz= new Karpuz(100.0, LocalDate.now(),8.0, true);

        assertEquals(80.0, karpuz.teorikSuHesapla(100.0), 0.001);
        assertEquals(20.0, karpuz.fireHesapla(100.0), 0.001);
    }

    @Test
    public void karpuzStokDegeriTesti(){
        //50kg karpuz* 20tl= 1000tl
        Karpuz karpuz= new Karpuz(50.0, LocalDate.now(), 8.0, true);
        assertEquals(1000.0, karpuz.maliyetHesapla(), 0.001);
    }



}
