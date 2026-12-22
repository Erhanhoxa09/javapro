package com.example.otel;

import java.time.LocalDate;

// REZERVASYON SINIFI: Kim, hangi otelde, hangi odada, hangi tarihlerde, kaç liraya kalacak?
public class Rezervasyon {

    // ENCAPSULATION: Alanlar private. set metodu yok, çünkü yapılan rezervasyon sonradan değişmesin
    private int no;              // Rezervasyon numarası
    private Musteri musteri;     // Rezervasyonu yapan müşteri
    private Otel otel;           // Kalınacak otel
    private Oda oda;             // Kalınacak oda (Standart, Deluxe veya Suit olabilir)
    private LocalDate giris;     // Giriş tarihi
    private LocalDate cikis;     // Çıkış tarihi
    private double toplamFiyat;  // Rezervasyon anında hesaplanan fiyat

    // CONSTRUCTOR: Rezervasyonun bütün bilgilerini alır
    public Rezervasyon(int no, Musteri musteri, Otel otel, Oda oda,
                       LocalDate giris, LocalDate cikis, double toplamFiyat) {
        this.no = no;                   // Numarayı ata
        this.musteri = musteri;         // Müşteriyi ata
        this.otel = otel;               // Oteli ata
        this.oda = oda;                 // Odayı ata
        this.giris = giris;             // Giriş tarihini ata
        this.cikis = cikis;             // Çıkış tarihini ata
        this.toplamFiyat = toplamFiyat; // Fiyatı ata
    }

    // GET METOTLARI: Bilgilerin dışarıdan okunmasını sağlar
    public int getNo() {
        return no; // Rezervasyon numarasını döndür
    }

    public Musteri getMusteri() {
        return musteri; // Müşteriyi döndür
    }

    public Otel getOtel() {
        return otel; // Oteli döndür
    }

    public Oda getOda() {
        return oda; // Odayı döndür
    }

    public LocalDate getGiris() {
        return giris; // Giriş tarihini döndür
    }

    public LocalDate getCikis() {
        return cikis; // Çıkış tarihini döndür
    }

    public double getToplamFiyat() {
        return toplamFiyat; // Toplam fiyatı döndür
    }
}
