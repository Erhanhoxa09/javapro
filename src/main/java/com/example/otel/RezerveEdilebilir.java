package com.example.otel;

import java.time.LocalDate;

// INTERFACE (Arayüz): Rezerve edilebilen bir şeyin NE yapabilmesi gerektiğini söyler.
// NASIL yapılacağını söylemez, bu yüzden metotların içi yoktur. İçini Oda sınıfı doldurur.
public interface RezerveEdilebilir {

    boolean musaitMi(LocalDate giris, LocalDate cikis); // Bu tarihlerde boş mu?

    void rezervasyonEkle(Rezervasyon rezervasyon) throws OdaDoluException; // Rezervasyon ekle, doluysa hata fırlat

    void rezervasyonSil(Rezervasyon rezervasyon); // Rezervasyonu iptal et
}
