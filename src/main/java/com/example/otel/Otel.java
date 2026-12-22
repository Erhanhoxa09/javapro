package com.example.otel;

import java.time.LocalDate;
import java.util.ArrayList;

// OTEL SINIFI: Zincirdeki tek bir oteli temsil eder ve o otelin odalarını tutar.
public class Otel {

    // ENCAPSULATION: Alanlar private
    private String ad;              // Otelin adı
    private String sehir;           // Otelin bulunduğu şehir
    private ArrayList<Oda> odalar;  // POLYMORPHISM: Bu liste her tipten odayı bir arada tutar

    // CONSTRUCTOR: Otelin adını ve şehrini alır
    public Otel(String ad, String sehir) {
        this.ad = ad;                    // Adı ata
        this.sehir = sehir;              // Şehri ata
        this.odalar = new ArrayList<>(); // Boş oda listesi oluştur
    }

    // Parametre tipi Oda olduğu için Standart, Deluxe ve Suit odaların hepsi eklenebilir
    public void odaEkle(Oda oda) {
        odalar.add(oda); // Odayı listeye ekle
    }

    // Numarası verilen odayı bulur
    public Oda odaBul(int odaNo) {
        for (Oda oda : odalar) {           // Bütün odalara bak
            if (oda.getOdaNo() == odaNo) { // Numara aynıysa
                return oda;                // bu odayı döndür
            }
        }
        throw new IllegalArgumentException("Oda bulunamadı: " + odaNo); // Hiçbiri uymadıysa hata fırlat
    }

    // Verilen tarihlerde otelin ne kadarı dolu? (0 = boş, 0.5 = yarısı dolu, 1 = tamamen dolu)
    public double dolulukOrani(LocalDate giris, LocalDate cikis) {
        int doluOda = 0;                         // Dolu oda sayacı
        for (Oda oda : odalar) {                 // Bütün odalara bak
            if (!oda.musaitMi(giris, cikis)) {   // Oda müsait değilse
                doluOda++;                       // sayacı artır
            }
        }
        return (double) doluOda / odalar.size(); // Dolu oda / toplam oda (double: küsurat kaybolmasın)
    }

    // Odanın o tarihlerdeki dinamik fiyatını verir (doluluğu kendisi hesaplayıp odaya gönderir)
    public double odaFiyati(Oda oda, LocalDate giris, LocalDate cikis) {
        return oda.fiyatHesapla(giris, cikis, dolulukOrani(giris, cikis));
    }

    // GET METOTLARI
    public String getAd() {
        return ad; // Otelin adını döndür
    }

    public ArrayList<Oda> getOdalar() {
        return odalar; // Oda listesini döndür
    }

    @Override // OVERRIDING: Otel, açılır kutuda "Mavi Deniz (Antalya)" şeklinde görünsün
    public String toString() {
        return ad + " (" + sehir + ")";
    }
}
