package com.example.otel;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

// DOSYA İŞLEMLERİ SINIFI: Rezervasyonları metin dosyasına yazar ve dosyadan geri okur.
// Böylece program kapanınca rezervasyonlar kaybolmaz.
// Dosyadaki her satır: no;otel;odaNo;adSoyad;telefon;giris;cikis;fiyat
public class DosyaIslemleri {

    private String dosyaAdi; // Kayıtların tutulduğu dosyanın adı

    // CONSTRUCTOR: Hangi dosyayla çalışacağını alır
    public DosyaIslemleri(String dosyaAdi) {
        this.dosyaAdi = dosyaAdi;
    }

    // Bütün rezervasyonları dosyaya yazar (dosya her seferinde baştan yazılır)
    public void kaydet(ArrayList<Rezervasyon> rezervasyonlar) throws IOException {
        // try-with-resources: İş bitince dosyayı otomatik kapatır. UTF-8: Türkçe harfler bozulmasın
        try (PrintWriter yazici = new PrintWriter(dosyaAdi, "UTF-8")) {
            for (Rezervasyon r : rezervasyonlar) { // Her rezervasyon için bir satır yaz
                yazici.println(r.getNo() + ";"
                        + r.getOtel().getAd() + ";"
                        + r.getOda().getOdaNo() + ";"
                        + r.getMusteri().getAdSoyad() + ";"
                        + r.getMusteri().getTelefon() + ";"
                        + r.getGiris() + ";"
                        + r.getCikis() + ";"
                        + r.getToplamFiyat());
            }
        }
    }

    // Program açılırken dosyadaki rezervasyonları okuyup odalara yerleştirir
    public void yukle(OtelZinciri zincir) throws IOException {
        File dosya = new File(dosyaAdi); // Dosyayı temsil eden nesne
        if (!dosya.exists()) {           // Dosya yoksa (ilk açılış)
            return;                      // okuyacak bir şey yok, metottan çık
        }
        try (Scanner okuyucu = new Scanner(dosya, "UTF-8")) { // Dosyayı okumak için aç
            while (okuyucu.hasNextLine()) {                   // Okunacak satır kaldıkça
                satirYukle(okuyucu.nextLine(), zincir);       // satırı oku ve işle
            }
        }
    }

    // Tek bir satırı rezervasyona çevirir
    private void satirYukle(String satir, OtelZinciri zincir) {
        try {
            String[] p = satir.split(";");                       // Satırı ; işaretinden parçalara ayır
            Otel otel = zincir.otelBul(p[1]);                    // 2. parça otelin adı
            Oda oda = otel.odaBul(Integer.parseInt(p[2]));       // 3. parça oda numarası
            Musteri musteri = new Musteri(p[3], p[4]);           // 4. ve 5. parça müşteri bilgileri
            Rezervasyon r = new Rezervasyon(Integer.parseInt(p[0]), musteri, otel, oda,
                    LocalDate.parse(p[5]), LocalDate.parse(p[6]), Double.parseDouble(p[7]));
            oda.rezervasyonEkle(r);                              // Rezervasyonu odasına ekle
        } catch (Exception e) { // Satır bozuksa program çökmesin, o satırı atlayıp devam et
            System.out.println("Hatalı satır atlandı: " + satir);
        }
    }
}
