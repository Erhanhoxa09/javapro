package com.example.otel;

// ÖZEL İSTİSNA SINIFI: Dolu bir odaya rezervasyon yapılmak istenince fırlatılır.
// Exception'dan türediği için "kontrollü" istisnadır, yani Java bizi try-catch yazmaya zorlar.
public class OdaDoluException extends Exception {

    public OdaDoluException(int odaNo) {
        super(odaNo + " numaralı oda seçilen tarihlerde dolu!"); // Mesajı üst sınıfa (Exception) gönder
    }
}
