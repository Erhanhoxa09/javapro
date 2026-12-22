package com.example.otel;

// INHERITANCE (Kalıtım): StandartOda, Oda sınıfının bütün özelliklerini miras alır.
public class StandartOda extends Oda {

    // CONSTRUCTOR: Bilgileri üst sınıfın (Oda) yapıcısına gönderir
    public StandartOda(int odaNo, double gecelikFiyat) {
        super(odaNo, gecelikFiyat); // super = üst sınıfın yapıcısını çağır
    }

    @Override // OVERRIDING: Oda sınıfındaki soyut metodun içini dolduruyoruz
    public String getTip() {
        return "Standart"; // Ekranda görünecek oda tipi
    }

    @Override // OVERRIDING: Standart odanın fiyatı = gecelik fiyat x gece sayısı
    public double fiyatHesapla(int geceSayisi) {
        return getGecelikFiyat() * geceSayisi; // Ek ücret yok
    }
}
