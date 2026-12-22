package com.example.otel;

import java.time.LocalDate;
import java.util.ArrayList;

// OTEL ZİNCİRİ SINIFI: Bütün otelleri tutar ve rezervasyon işlemlerini yönetir.
public class OtelZinciri {

    private ArrayList<Otel> oteller; // Zincire bağlı oteller

    // CONSTRUCTOR: Başta boş bir otel listesi oluşturur
    public OtelZinciri() {
        this.oteller = new ArrayList<>();
    }

    // Hazır bir oteli zincire ekler
    public void otelEkle(Otel otel) {
        oteller.add(otel);
    }

    // OVERLOADING: Aynı isim, farklı parametreler. Oteli odalarıyla birlikte oluşturup ekler.
    public void otelEkle(String ad, String sehir, double tabanFiyat) {
        Otel otel = new Otel(ad, sehir);                       // Yeni otel oluştur
        otel.odaEkle(new StandartOda(101, tabanFiyat));        // 2 standart oda
        otel.odaEkle(new StandartOda(102, tabanFiyat));
        otel.odaEkle(new DeluxeOda(201, tabanFiyat * 1.5));    // 2 deluxe oda
        otel.odaEkle(new DeluxeOda(202, tabanFiyat * 1.5));
        otel.odaEkle(new SuitOda(301, tabanFiyat * 2.5));      // 1 suit oda
        otelEkle(otel);                                        // Yukarıdaki otelEkle metodunu çağır
    }

    // Adı verilen oteli bulur
    public Otel otelBul(String ad) {
        for (Otel otel : oteller) {        // Bütün otellere bak
            if (otel.getAd().equals(ad)) { // Metinler == ile değil equals ile karşılaştırılır
                return otel;               // Bulunan oteli döndür
            }
        }
        throw new IllegalArgumentException("Otel bulunamadı: " + ad); // Bulunamadıysa hata fırlat
    }

    // Tarihlerin mantıklı olup olmadığını kontrol eder, yanlışsa hata fırlatır
    public void tarihKontrol(LocalDate giris, LocalDate cikis) {
        if (giris.isBefore(LocalDate.now())) { // Giriş tarihi bugünden önceyse
            throw new IllegalArgumentException("Geçmiş bir tarihe rezervasyon yapılamaz.");
        }
        if (!cikis.isAfter(giris)) { // Çıkış tarihi girişten sonra değilse
            throw new IllegalArgumentException("Çıkış tarihi giriş tarihinden sonra olmalı.");
        }
    }

    // Yeni rezervasyon yapar. Oda doluysa OdaDoluException fırlar.
    public Rezervasyon rezervasyonYap(Otel otel, Oda oda, Musteri musteri,
                                      LocalDate giris, LocalDate cikis) throws OdaDoluException {
        tarihKontrol(giris, cikis);                       // 1) Tarihleri kontrol et
        double fiyat = otel.odaFiyati(oda, giris, cikis); // 2) Dinamik fiyatı hesapla
        Rezervasyon yeni = new Rezervasyon(siradakiNo(), musteri, otel, oda, giris, cikis, fiyat); // 3) Oluştur
        oda.rezervasyonEkle(yeni);                        // 4) Odaya ekle (doluysa burada hata fırlar)
        return yeni;                                      // 5) Oluşan rezervasyonu geri döndür
    }

    // Rezervasyonu iptal eder
    public void rezervasyonIptal(Rezervasyon rezervasyon) {
        rezervasyon.getOda().rezervasyonSil(rezervasyon); // Rezervasyonun odasını bul, oradan sil
    }

    // Bütün otellerin bütün rezervasyonlarını tek listede toplar
    public ArrayList<Rezervasyon> tumRezervasyonlar() {
        ArrayList<Rezervasyon> liste = new ArrayList<>(); // Sonuç listesi
        for (Otel otel : oteller) {                       // Her oteli gez
            for (Oda oda : otel.getOdalar()) {            // Oteldeki her odayı gez
                liste.addAll(oda.getRezervasyonlar());    // Odanın rezervasyonlarını listeye ekle
            }
        }
        return liste;
    }

    // Zincirin toplam gelirini hesaplar
    public double toplamGelir() {
        double toplam = 0;                           // Toplam 0'dan başlar
        for (Rezervasyon r : tumRezervasyonlar()) {  // Yukarıdaki metodu tekrar kullanıyoruz
            toplam = toplam + r.getToplamFiyat();    // Her rezervasyonun fiyatını ekle
        }
        return toplam;
    }

    // Yeni rezervasyona verilecek numarayı bulur (en büyük numara + 1)
    private int siradakiNo() {
        int enBuyuk = 0;                             // Hiç rezervasyon yoksa 0 kalır
        for (Rezervasyon r : tumRezervasyonlar()) {  // Bütün rezervasyonlara bak
            if (r.getNo() > enBuyuk) {               // Daha büyük numara bulursan
                enBuyuk = r.getNo();                 // onu sakla
            }
        }
        return enBuyuk + 1;                          // Bir fazlasını döndür
    }

    public ArrayList<Otel> getOteller() {
        return oteller; // Otel listesini döndür
    }
}
