package com.example.otel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

// ABSTRACT CLASS (Soyut Sınıf): Bütün odaların ortak özelliklerini tutar.
// Soyut olduğu için "new Oda()" yazılamaz. Sadece alt sınıflarından nesne üretilir.
// INTERFACE kullanımı: RezerveEdilebilir arayüzündeki metotların içi burada yazılır.
public abstract class Oda implements RezerveEdilebilir {

    // Sabitler: Dinamik fiyat kuralları tek yerde dursun, değiştirmek kolay olsun
    private static final double YAZ_CARPANI = 1.25;      // Yaz aylarında fiyat %25 artar
    private static final double DOLULUK_CARPANI = 1.20;  // Otel kalabalıksa fiyat %20 artar
    private static final double DOLULUK_SINIRI = 0.50;   // Otelin yarısı doluysa kalabalık sayılır

    // ENCAPSULATION (Kapsülleme): Alanlar private, dışarıdan sadece get metotlarıyla okunur
    private int odaNo;                             // Oda numarası (101, 201 gibi)
    private double gecelikFiyat;                   // Bir gecelik temel fiyat
    private ArrayList<Rezervasyon> rezervasyonlar; // Bu odaya yapılmış rezervasyonlar

    // CONSTRUCTOR (Yapıcı metot): Alt sınıflar bunu super(...) ile çağırır
    public Oda(int odaNo, double gecelikFiyat) {
        this.odaNo = odaNo;                    // Parametredeki değeri nesnenin alanına ata
        this.gecelikFiyat = gecelikFiyat;      // Temel fiyatı ata
        this.rezervasyonlar = new ArrayList<>(); // Başta hiç rezervasyon yok, boş liste oluştur
    }

    // SOYUT METOTLAR: İçleri yok. Her oda tipi bunları kendine göre yazmak zorunda.
    public abstract String getTip(); // Odanın tipi (Standart, Deluxe, Suit)

    public abstract double fiyatHesapla(int geceSayisi); // Odanın sezon ve doluluk eklenmemiş fiyatı

    // OVERLOADING (Aşırı Yükleme): Yukarıdakiyle aynı isimde ama parametreleri farklı.
    // DİNAMİK FİYAT burada hesaplanır: tarihe ve otelin doluluğuna göre fiyat değişir.
    public double fiyatHesapla(LocalDate giris, LocalDate cikis, double dolulukOrani) {
        int geceSayisi = (int) ChronoUnit.DAYS.between(giris, cikis); // İki tarih arasındaki gece sayısı

        // POLYMORPHISM (Çok Biçimlilik): Oda hangi tipteyse onun fiyatHesapla metodu çalışır
        double fiyat = fiyatHesapla(geceSayisi);

        if (yazSezonuMu(giris)) {              // Giriş tarihi yaz ayındaysa
            fiyat = fiyat * YAZ_CARPANI;       // fiyatı artır
        }
        if (dolulukOrani >= DOLULUK_SINIRI) {  // Otelin en az yarısı doluysa
            fiyat = fiyat * DOLULUK_CARPANI;   // fiyatı artır
        }
        return Math.round(fiyat);              // Kuruşlarla uğraşmamak için tam sayıya yuvarla
    }

    // Haziran, Temmuz ve Ağustos aylarını yaz sezonu kabul ediyoruz
    private boolean yazSezonuMu(LocalDate tarih) {
        int ay = tarih.getMonthValue(); // Ayın numarası (Ocak = 1)
        return ay >= 6 && ay <= 8;      // 6, 7 veya 8 ise true döner
    }

    @Override // Arayüzden gelen metot: oda bu tarihlerde boş mu?
    public boolean musaitMi(LocalDate giris, LocalDate cikis) {
        for (Rezervasyon r : rezervasyonlar) { // Odanın bütün rezervasyonlarına bak
            // Yeni giriş eski çıkıştan önceyse VE yeni çıkış eski girişten sonraysa tarihler çakışır
            if (giris.isBefore(r.getCikis()) && cikis.isAfter(r.getGiris())) {
                return false; // Çakışma var, oda dolu
            }
        }
        return true; // Hiç çakışma yok, oda boş
    }

    @Override // Arayüzden gelen metot: odaya rezervasyon ekler
    public void rezervasyonEkle(Rezervasyon rezervasyon) throws OdaDoluException {
        if (!musaitMi(rezervasyon.getGiris(), rezervasyon.getCikis())) { // Oda bu tarihlerde boş değilse
            throw new OdaDoluException(odaNo); // kendi yazdığımız hatayı fırlat
        }
        rezervasyonlar.add(rezervasyon); // Boşsa listeye ekle
    }

    @Override // Arayüzden gelen metot: rezervasyonu iptal eder
    public void rezervasyonSil(Rezervasyon rezervasyon) {
        rezervasyonlar.remove(rezervasyon); // Listeden çıkar
    }

    // GET METOTLARI: private alanların dışarıdan okunmasını sağlar
    public int getOdaNo() {
        return odaNo; // Oda numarasını döndür
    }

    public double getGecelikFiyat() {
        return gecelikFiyat; // Bir gecelik temel fiyatı döndür
    }

    public ArrayList<Rezervasyon> getRezervasyonlar() {
        return rezervasyonlar; // Odanın rezervasyon listesini döndür
    }
}
