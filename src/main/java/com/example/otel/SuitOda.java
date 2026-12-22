package com.example.otel;

// INHERITANCE (Kalıtım): SuitOda da bir Oda'dır. Farkı, %10 özel hizmet bedeli alınmasıdır.
public class SuitOda extends Oda {

    private static final double HIZMET_CARPANI = 1.10; // %10 özel hizmet bedeli

    // CONSTRUCTOR: Bilgileri üst sınıfın (Oda) yapıcısına gönderir
    public SuitOda(int odaNo, double gecelikFiyat) {
        super(odaNo, gecelikFiyat); // super = üst sınıfın yapıcısını çağır
    }

    @Override // OVERRIDING: Bu odanın tipini döndürür
    public String getTip() {
        return "Suit"; // Ekranda görünecek oda tipi
    }

    @Override // OVERRIDING: Toplam fiyata %10 hizmet bedeli eklenir
    public double fiyatHesapla(int geceSayisi) {
        return getGecelikFiyat() * geceSayisi * HIZMET_CARPANI; // Fiyat x gece x 1.10
    }
}
