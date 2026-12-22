package com.example.otel;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.time.LocalDate;

// CONTROLLER SINIFI: Ekran (otel-view.fxml) ile diğer sınıflar arasındaki köprüdür.
// Butona basılınca buradaki metotlar çalışır. Hesaplamayı kendisi yapmaz, ilgili sınıfa yaptırır.
public class OtelController {

    // @FXML: Bu değişkenler, FXML dosyasında aynı fx:id'ye sahip ekran elemanlarına bağlanır
    @FXML private ComboBox<Otel> otelKutusu;   // Otel seçim kutusu
    @FXML private DatePicker girisTarihi;      // Giriş tarihi seçici
    @FXML private DatePicker cikisTarihi;      // Çıkış tarihi seçici
    @FXML private TextField adSoyadAlani;      // Ad soyad yazılan kutu
    @FXML private TextField telefonAlani;      // Telefon yazılan kutu

    @FXML private TableView<Oda> odaTablosu;              // Seçilen otelin odaları
    @FXML private TableColumn<Oda, Integer> odaNoSutunu;
    @FXML private TableColumn<Oda, String> odaTipSutunu;
    @FXML private TableColumn<Oda, String> odaDurumSutunu;
    @FXML private TableColumn<Oda, String> odaFiyatSutunu;

    @FXML private TableView<Rezervasyon> rezervasyonTablosu; // Zincirdeki bütün rezervasyonlar
    @FXML private TableColumn<Rezervasyon, Integer> noSutunu;
    @FXML private TableColumn<Rezervasyon, String> musteriSutunu;
    @FXML private TableColumn<Rezervasyon, String> telefonSutunu;
    @FXML private TableColumn<Rezervasyon, String> otelSutunu;
    @FXML private TableColumn<Rezervasyon, String> odaSutunu;
    @FXML private TableColumn<Rezervasyon, LocalDate> girisSutunu;
    @FXML private TableColumn<Rezervasyon, LocalDate> cikisSutunu;
    @FXML private TableColumn<Rezervasyon, String> fiyatSutunu;

    @FXML private Label dolulukLabel; // Doluluk oranı yazısı
    @FXML private Label gelirLabel;   // Toplam gelir yazısı
    @FXML private Label mesajLabel;   // Başarı ve hata mesajları

    private OtelZinciri zincir = new OtelZinciri();                             // Bütün oteller burada
    private DosyaIslemleri dosya = new DosyaIslemleri("rezervasyonlar.txt");    // Kayıt dosyamız

    // Ekran açılınca JavaFX bu metodu otomatik çağırır
    @FXML
    private void initialize() {
        otelleriOlustur();        // 1) Otelleri ve odaları hazırla
        sutunlariAyarla();        // 2) Tabloların hangi bilgiyi göstereceğini söyle
        kayitlariYukle();         // 3) Eski rezervasyonları dosyadan oku

        girisTarihi.setValue(LocalDate.now());             // Giriş: bugün
        cikisTarihi.setValue(LocalDate.now().plusDays(1)); // Çıkış: yarın
        otelKutusu.getItems().addAll(zincir.getOteller()); // Otelleri açılır kutuya ekle
        otelKutusu.getSelectionModel().selectFirst();      // İlk oteli seçili yap

        ekraniYenile();           // 4) Tabloları doldur
    }

    // Zincirdeki otelleri oluşturur (ad, şehir, taban fiyat)
    private void otelleriOlustur() {
        zincir.otelEkle("Mavi Deniz", "Antalya", 2500);
        zincir.otelEkle("Mavi Boğaz", "İstanbul", 2000);
        zincir.otelEkle("Mavi Vadi", "Nevşehir", 1800);
    }

    // Her sütuna, satırdaki nesnenin hangi bilgisini göstereceğini söyler (s = satır)
    private void sutunlariAyarla() {
        odaNoSutunu.setCellValueFactory(s -> new ReadOnlyObjectWrapper<>(s.getValue().getOdaNo()));
        odaTipSutunu.setCellValueFactory(s -> new ReadOnlyStringWrapper(s.getValue().getTip())); // Polymorphism
        odaDurumSutunu.setCellValueFactory(s -> new ReadOnlyStringWrapper(durumYaz(s.getValue())));
        odaFiyatSutunu.setCellValueFactory(s -> new ReadOnlyStringWrapper(odaFiyatiYaz(s.getValue())));

        noSutunu.setCellValueFactory(s -> new ReadOnlyObjectWrapper<>(s.getValue().getNo()));
        musteriSutunu.setCellValueFactory(s -> new ReadOnlyStringWrapper(s.getValue().getMusteri().getAdSoyad()));
        telefonSutunu.setCellValueFactory(s -> new ReadOnlyStringWrapper(s.getValue().getMusteri().getTelefon()));
        otelSutunu.setCellValueFactory(s -> new ReadOnlyStringWrapper(s.getValue().getOtel().getAd()));
        odaSutunu.setCellValueFactory(s -> new ReadOnlyStringWrapper(
                s.getValue().getOda().getOdaNo() + " - " + s.getValue().getOda().getTip()));
        girisSutunu.setCellValueFactory(s -> new ReadOnlyObjectWrapper<>(s.getValue().getGiris()));
        cikisSutunu.setCellValueFactory(s -> new ReadOnlyObjectWrapper<>(s.getValue().getCikis()));
        fiyatSutunu.setCellValueFactory(s -> new ReadOnlyStringWrapper(paraYaz(s.getValue().getToplamFiyat())));
    }

    // Program açılırken dosyadaki rezervasyonları yükler
    private void kayitlariYukle() {
        try {
            dosya.yukle(zincir); // Dosyayı oku
        } catch (IOException e) { // Dosya okunamazsa program çökmesin
            System.out.println("Dosya okunamadı: " + e.getMessage());
        }
    }

    // Otel veya tarih değişince çalışır: odaları durum ve fiyatlarıyla listeler
    @FXML
    private void odalariListele() {
        Otel otel = otelKutusu.getValue();        // Seçili otel
        LocalDate giris = girisTarihi.getValue(); // Seçili giriş tarihi
        LocalDate cikis = cikisTarihi.getValue(); // Seçili çıkış tarihi

        odaTablosu.getItems().clear();                          // Tabloyu boşalt
        if (otel == null || giris == null || cikis == null) {   // Seçimler tamamlanmadıysa
            return;                                             // bir şey yapma
        }
        try {
            zincir.tarihKontrol(giris, cikis);                  // Tarihler yanlışsa hata fırlar
            odaTablosu.getItems().addAll(otel.getOdalar());     // Otelin odalarını tabloya ekle
            odaTablosu.refresh();                               // Fiyat ve durum yeniden hesaplansın
            dolulukLabel.setText("Doluluk: %" + Math.round(otel.dolulukOrani(giris, cikis) * 100));
            mesajGoster("Rezervasyon için tablodan bir oda seçin.", false);
        } catch (IllegalArgumentException e) {
            mesajGoster(e.getMessage(), true);                  // Hata mesajını ekranda göster
        }
    }

    // "Rezervasyon Yap" butonuna basılınca çalışır
    @FXML
    private void rezervasyonYap() {
        Oda oda = odaTablosu.getSelectionModel().getSelectedItem(); // Tabloda seçilen oda
        if (oda == null) {                                          // Oda seçilmediyse
            mesajGoster("Önce tablodan bir oda seçin.", true);      // uyar
            return;                                                 // ve çık
        }
        try {
            // Müşteriyi oluştur (bilgiler hatalıysa IllegalArgumentException fırlar)
            Musteri musteri = new Musteri(adSoyadAlani.getText().trim(), telefonAlani.getText().trim());

            // Rezervasyonu yap (oda doluysa OdaDoluException fırlar)
            Rezervasyon yeni = zincir.rezervasyonYap(otelKutusu.getValue(), oda, musteri,
                    girisTarihi.getValue(), cikisTarihi.getValue());

            adSoyadAlani.clear();  // Formu temizle
            telefonAlani.clear();
            ekraniYenile();        // Tabloları güncelle
            mesajGoster("Rezervasyon yapıldı. Toplam: " + paraYaz(yeni.getToplamFiyat()), false);
            dosyayaKaydet();       // Dosyaya yaz
        } catch (IllegalArgumentException | OdaDoluException e) { // Hatalı bilgi veya dolu oda
            mesajGoster(e.getMessage(), true);                    // Hatanın mesajını göster
        }
    }

    // "Seçili Rezervasyonu İptal Et" butonuna basılınca çalışır
    @FXML
    private void rezervasyonIptal() {
        Rezervasyon secili = rezervasyonTablosu.getSelectionModel().getSelectedItem(); // Seçili satır
        if (secili == null) { // Satır seçilmediyse
            mesajGoster("Önce iptal edilecek rezervasyonu seçin.", true);
            return;
        }

        Alert onay = new Alert(Alert.AlertType.CONFIRMATION); // Emin misiniz penceresi
        onay.setTitle("İptal Onayı");
        onay.setHeaderText("Rezervasyon iptal edilsin mi?");
        onay.setContentText(secili.getMusteri().getAdSoyad() + " adına yapılan rezervasyon silinecek.");
        if (onay.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) { // Tamam'a basılmadıysa
            return;                                                          // vazgeç
        }

        zincir.rezervasyonIptal(secili); // Rezervasyonu sil
        ekraniYenile();                  // Tabloları güncelle
        mesajGoster("Rezervasyon iptal edildi.", false);
        dosyayaKaydet();                 // Dosyayı güncelle
    }

    // Rezervasyonları dosyaya yazar. İki yerde lazım olduğu için ayrı metot yaptık.
    private void dosyayaKaydet() {
        try {
            dosya.kaydet(zincir.tumRezervasyonlar());
        } catch (IOException e) { // Dosyaya yazılamazsa kullanıcıya haber ver
            mesajGoster("Kayıt dosyasına yazılamadı: " + e.getMessage(), true);
        }
    }

    // Ekrandaki iki tabloyu ve toplam geliri günceller
    private void ekraniYenile() {
        odalariListele();
        rezervasyonTablosu.getItems().setAll(zincir.tumRezervasyonlar());
        gelirLabel.setText("Toplam Gelir: " + paraYaz(zincir.toplamGelir()));
    }

    // Odanın seçili tarihlerdeki durumunu yazı olarak verir
    private String durumYaz(Oda oda) {
        if (oda.musaitMi(girisTarihi.getValue(), cikisTarihi.getValue())) {
            return "Müsait";
        }
        return "Dolu";
    }

    // Odanın seçili tarihlerdeki dinamik fiyatını yazı olarak verir
    private String odaFiyatiYaz(Oda oda) {
        return paraYaz(otelKutusu.getValue().odaFiyati(oda, girisTarihi.getValue(), cikisTarihi.getValue()));
    }

    // Sayıyı para biçiminde yazar (4500 -> 4.500 TL)
    private String paraYaz(double tutar) {
        return String.format("%,.0f TL", tutar);
    }

    // Ekranın altında mesaj gösterir: hata ise kırmızı, değilse yeşil
    private void mesajGoster(String mesaj, boolean hata) {
        mesajLabel.setText(mesaj);
        if (hata) {
            mesajLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #b91c1c;"); // Kırmızı
        } else {
            mesajLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #047857;"); // Yeşil
        }
    }
}
