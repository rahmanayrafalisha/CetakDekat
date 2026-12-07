package com.mycompany.cetakdekat;

import java.util.Locale;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class PrimaryController {

    // Komponen navigasi
    @FXML
    private StackPane halamanUtama;

    @FXML
    private VBox halamanBeranda;

    @FXML
    private ScrollPane scrollTempat;

    @FXML
    private ScrollPane scrollRiwayat;

    @FXML
    private VBox halamanTempat;

    @FXML
    private VBox halamanHitung;

    @FXML
    private VBox halamanRiwayat;

    // Komponen perhitungan
    @FXML
    private ComboBox<String> pilihanTempat;

    @FXML
    private ComboBox<String> pilihanLayanan;

    @FXML
    private TextField jumlahLembar;

    @FXML
    private Label hasilTempat;

    @FXML
    private Label hasilLayanan;

    @FXML
    private Label hasilJumlah;

    @FXML
    private Label hasilTotal;

    @FXML
    private Label pesanRiwayat;

    // Data tempat fotocopy
    private TempatFotocopy tempat1;
    private TempatFotocopy tempat2;

    @FXML
    public void initialize() {

        tempat1 = new TempatFotocopy(
                "Fotocopy A",
                "Sekitar Universitas Lampung",
                "Belum tersedia",
                200, 500, 300
        );

        tempat2 = new TempatFotocopy(
                "Fotocopy B",
                "Sekitar Universitas Lampung",
                "Belum tersedia",
                250, 600, 350
        );

        pilihanTempat.getItems().addAll(
                "Fotocopy A",
                "Fotocopy B"
        );

        pilihanLayanan.getItems().addAll(
                "Fotocopy Hitam Putih",
                "Fotocopy Warna",
                "Cetak Dokumen"
        );

        bukaBeranda();
    }

    // Mengatur halaman yang ditampilkan
    private void tampilkanHalaman(Node halamanDipilih) {

        halamanBeranda.setVisible(false);
        halamanBeranda.setManaged(false);

        scrollTempat.setVisible(false);
        scrollTempat.setManaged(false);

        halamanHitung.setVisible(false);
        halamanHitung.setManaged(false);

        scrollRiwayat.setVisible(false);
        scrollRiwayat.setManaged(false);

        halamanDipilih.setVisible(true);
        halamanDipilih.setManaged(true);
    }

    // Menu Beranda
    @FXML
    private void bukaBeranda() {
        tampilkanHalaman(halamanBeranda);
    }

    // Menu Tempat Fotocopy
    @FXML
    private void bukaTempat() {
        tampilkanHalaman(scrollTempat);
    }

    // Menu Hitung Biaya
    @FXML
    private void bukaHitung() {
        tampilkanHalaman(halamanHitung);
    }

    // Menu Riwayat
    @FXML
    private void bukaRiwayat() {
        tampilkanHalaman(scrollRiwayat);
    }

    // Proses menghitung biaya
    @FXML
    private void hitungBiaya() {

        if (pilihanTempat.getValue() == null
                || pilihanLayanan.getValue() == null
                || jumlahLembar.getText().trim().isEmpty()) {

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Input Belum Lengkap",
                    "Mohon lengkapi semua data terlebih dahulu."
            );

            return;
        }

        try {

            int jumlah = Integer.parseInt(
                    jumlahLembar.getText().trim()
            );

            if (jumlah <= 0) {

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Jumlah Tidak Valid",
                        "Jumlah lembar harus lebih dari 0."
                );

                return;
            }

            TempatFotocopy tempatDipilih;

            if (pilihanTempat.getValue().equals("Fotocopy A")) {
                tempatDipilih = tempat1;
            } else {
                tempatDipilih = tempat2;
            }

            int harga = 0;
            String layanan = pilihanLayanan.getValue();

            switch (layanan) {

                case "Fotocopy Hitam Putih":
                    harga = tempatDipilih.getHargaHitamPutih();
                    break;

                case "Fotocopy Warna":
                    harga = tempatDipilih.getHargaWarna();
                    break;

                case "Cetak Dokumen":
                    harga = tempatDipilih.getHargaCetak();
                    break;
            }

            long total = (long) harga * jumlah;

            String totalRupiah = "Rp" + String.format(
                    Locale.forLanguageTag("id-ID"),
                    "%,d",
                    total
            );

            hasilTempat.setText(tempatDipilih.getNama());
            hasilLayanan.setText(layanan);
            hasilJumlah.setText(jumlah + " lembar");
            hasilTotal.setText(totalRupiah);

            tambahRiwayat(
                    tempatDipilih.getNama(),
                    layanan,
                    jumlah,
                    totalRupiah
            );

            tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Perhitungan Berhasil",
                    "Total biaya: " + totalRupiah
            );

        } catch (NumberFormatException e) {

            tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Input Tidak Valid",
                    "Jumlah lembar harus diisi menggunakan angka."
            );
        }
    }

    // Menambahkan hasil perhitungan ke riwayat
    private void tambahRiwayat(
            String namaTempat,
            String layanan,
            int jumlah,
            String total) {

        pesanRiwayat.setVisible(false);
        pesanRiwayat.setManaged(false);

        Label riwayat = new Label(
                "Tempat: " + namaTempat
                + "\nLayanan: " + layanan
                + "\nJumlah: " + jumlah + " lembar"
                + "\nTotal: " + total
        );

        riwayat.setWrapText(true);
        riwayat.setMaxWidth(Double.MAX_VALUE);

        riwayat.setStyle(
                "-fx-background-color: white;"
                + "-fx-padding: 15;"
                + "-fx-background-radius: 10;"
                + "-fx-text-fill: #526B80;"
                + "-fx-font-size: 13px;"
        );

        halamanRiwayat.getChildren().add(new Separator());
        halamanRiwayat.getChildren().add(riwayat);
    }

    // Menghapus semua riwayat
    @FXML
    private void hapusRiwayat() {

        while (halamanRiwayat.getChildren().size() > 3) {
            halamanRiwayat.getChildren().remove(3);
        }

        pesanRiwayat.setVisible(true);
        pesanRiwayat.setManaged(true);

        tampilkanAlert(
                Alert.AlertType.INFORMATION,
                "Riwayat Dihapus",
                "Semua riwayat perhitungan berhasil dihapus."
        );
    }

    // Menampilkan pesan
    private void tampilkanAlert(
            Alert.AlertType jenis,
            String judul,
            String pesan) {

        Alert alert = new Alert(jenis);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}