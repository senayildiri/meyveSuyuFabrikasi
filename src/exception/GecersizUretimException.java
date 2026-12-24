package exception;

/**
 * Üretim sırasında negatif miktar girilmesi, sıfır/geçersiz değer verilmesi
 * veya hatalı randıman hesaplanması gibi durumlarda fırlatılan özel hata sınıfı.
 * RuntimeException'dan türediği için "Unchecked Exception" türündedir.
 */
public class GecersizUretimException extends RuntimeException {

    // Hata mesajı alan yapıcı metot
    public GecersizUretimException(String mesaj) {
        super(mesaj);
    }

    // Hem mesaj hem de hatanın sebebini alan yapıcı metot
    public GecersizUretimException(String mesaj, Throwable sebep) {
        super(mesaj, sebep);
    }
}