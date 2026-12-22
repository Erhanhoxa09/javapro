module com.example.otel {
    requires javafx.controls; // Buton, tablo gibi ekran elemanları için gerekli
    requires javafx.fxml;     // FXML dosyasını okuyabilmek için gerekli

    opens com.example.otel to javafx.fxml; // FXML, controller içindeki @FXML alanlara erişebilsin
    exports com.example.otel;              // JavaFX, Main sınıfımızı çalıştırabilsin
}
