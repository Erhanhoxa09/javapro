package com.example.otel;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

// MAIN SINIFI: Programın başladığı yerdir. Tek görevi pencereyi açmaktır.
// INHERITANCE (Kalıtım): JavaFX'in hazır Application sınıfından türetilmiştir.
public class Main extends Application {

    @Override // OVERRIDING: Application sınıfındaki start metodunu kendimize göre yazıyoruz
    public void start(Stage pencere) throws IOException {
        FXMLLoader yukleyici = new FXMLLoader(Main.class.getResource("otel-view.fxml")); // Ekran tasarımını bul
        Scene sahne = new Scene(yukleyici.load(), 1150, 720); // Tasarımı yükle, pencere boyutunu ver
        pencere.setTitle("Otel Zinciri ve Dinamik Rezervasyon Sistemi"); // Pencere başlığı
        pencere.setScene(sahne); // Tasarımı pencereye yerleştir
        pencere.show(); // Pencereyi göster
    }

    public static void main(String[] args) {
        launch(); // JavaFX'i başlatır, o da yukarıdaki start metodunu çağırır
    }
}
