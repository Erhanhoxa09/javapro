package com.example.otel;

// INHERITANCE (Kalıtım): DeluxeOda da bir Oda'dır. Farkı, kahvaltı ücretinin eklenmesidir.
public class DeluxeOda extends Oda {

    private static final double KAHVALTI_UCRETI = 300; // Gece başına eklenen kahvaltı ücreti (TL)

    // CONSTRUCTOR: Bilgileri üst sınıfın (Oda) yapıcısına gönderir
    public DeluxeOda(int odaNo, double gecelikFiyat) {
        super(odaNo, gecelikFiyat); // super = üst sınıfın yapıcısını çağır
    }

    @Override // OVERRIDING: Bu odanın tipini döndürür
    public String getTip() {
        return "Deluxe"; // Ekranda görünecek oda tipi
    }

    @Override // OVERRIDING: Her gecenin fiyatına kahvaltı ücreti de eklenir
    public double fiyatHesapla(int geceSayisi) {
        return (getGecelikFiyat() + KAHVALTI_UCRETI) * geceSayisi; // (Oda + kahvaltı) x gece
    }
}
