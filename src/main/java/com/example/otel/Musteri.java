package com.example.otel;

// MÜŞTERİ SINIFI: Rezervasyon yapan kişinin bilgilerini tutar.
public class Musteri {

    // ENCAPSULATION (Kapsülleme): Alanlar private, değer atamak için set metodundan geçmek zorunlu
    private String adSoyad; // Müşterinin adı ve soyadı
    private String telefon; // Müşterinin cep telefonu

    // CONSTRUCTOR: Değerleri set metotlarıyla atar, böylece kontroller burada da çalışır
    public Musteri(String adSoyad, String telefon) {
        setAdSoyad(adSoyad); // Adı kontrol ederek ata
        setTelefon(telefon); // Telefonu kontrol ederek ata
    }

    public String getAdSoyad() {
        return adSoyad; // Ad soyadı döndür
    }

    public void setAdSoyad(String adSoyad) {
        // Dosyada bilgileri ; ile ayırdığımız için isimde ; olmasına izin vermiyoruz
        if (adSoyad.length() < 3 || adSoyad.contains(";")) {
            throw new IllegalArgumentException("Geçerli bir ad soyad giriniz."); // Hatalıysa hata fırlat
        }
        this.adSoyad = adSoyad; // Doğruysa ata
    }

    public String getTelefon() {
        return telefon; // Telefonu döndür
    }

    public void setTelefon(String telefon) {
        // 05\\d{9} = 05 ile başlasın, ardından 9 rakam gelsin (toplam 11 hane)
        if (!telefon.matches("05\\d{9}")) {
            throw new IllegalArgumentException("Telefon 05 ile başlamalı ve 11 rakam olmalı."); // Hata fırlat
        }
        this.telefon = telefon; // Doğruysa ata
    }
}
