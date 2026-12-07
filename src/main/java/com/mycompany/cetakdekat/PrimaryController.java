package com.mycompany.cetakdekat;

import com.mycompany.cetakdekat.model.TempatFotocopy;
import com.mycompany.cetakdekat.model.RiwayatPerhitungan;
import com.mycompany.cetakdekat.service.TempatService;
import com.mycompany.cetakdekat.service.RiwayatService;
import com.mycompany.cetakdekat.service.PerhitunganService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;


/**
 * Controller utama aplikasi CetakDekat.
 * Mengatur navigasi halaman, menampilkan data tempat fotocopy,
 * memproses input pengguna, dan mengelola tampilan riwayat.
 *
 * @author Rahmanayra Falisha A
 */
public class PrimaryController {

    @FXML
    private VBox halamanBeranda;

    @FXML
    private ScrollPane scrollTempat;

    @FXML
    private ScrollPane scrollHitung;

    @FXML
    private ScrollPane scrollRiwayat;

    @FXML
    private VBox halamanTempat;

    @FXML
    private VBox halamanHitung;

    @FXML
    private VBox halamanRiwayat;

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

    @FXML
    private Button navBeranda;

    @FXML
    private Button navTempat;

    @FXML
    private Button navHitung;

    @FXML
    private Button navRiwayat;

    @FXML
    private Button tombolMulaiHitung;

    @FXML
    private Button tombolHitungBiaya;

    private TempatService tempatService = new TempatService();
    private RiwayatService riwayatService = new RiwayatService();
    private PerhitunganService perhitunganService = new PerhitunganService();
    
    private ArrayList<TempatFotocopy> daftarTempat;
    private ArrayList<RiwayatPerhitungan> daftarRiwayat;

    private Button menuAktif;

    // Warna tombol navigasi
    private final String NAV_NORMAL =
            "-fx-background-color: transparent;"
            + "-fx-text-fill: #527A9D;"
            + "-fx-font-size: 14px;"
            + "-fx-font-weight: bold;"
            + "-fx-alignment: CENTER_LEFT;"
            + "-fx-padding: 13px 15px;"
            + "-fx-background-radius: 12px;"
            + "-fx-cursor: hand;";

    private final String NAV_HOVER =
            "-fx-background-color: #FCE8EF;"
            + "-fx-text-fill: #C46F8B;"
            + "-fx-font-size: 14px;"
            + "-fx-font-weight: bold;"
            + "-fx-alignment: CENTER_LEFT;"
            + "-fx-padding: 13px 15px;"
            + "-fx-background-radius: 12px;"
            + "-fx-cursor: hand;";

    private final String NAV_AKTIF =
            "-fx-background-color: #F5C6D4;"
            + "-fx-text-fill: #9D526D;"
            + "-fx-font-size: 14px;"
            + "-fx-font-weight: bold;"
            + "-fx-alignment: CENTER_LEFT;"
            + "-fx-padding: 13px 15px;"
            + "-fx-background-radius: 12px;"
            + "-fx-cursor: hand;";

    private final String NAV_PRESSED =
            "-fx-background-color: #E99EB7;"
            + "-fx-text-fill: white;"
            + "-fx-font-size: 14px;"
            + "-fx-font-weight: bold;"
            + "-fx-alignment: CENTER_LEFT;"
            + "-fx-padding: 13px 15px;"
            + "-fx-background-radius: 12px;"
            + "-fx-cursor: hand;";
   /**
    * Menginisialisasi tampilan aplikasi ketika pertama kali dibuka.
    * Memuat data tempat fotocopy dan riwayat dari CSV,
    * mengatur pilihan layanan, serta mengatur tampilan tombol.
    */

    @FXML
    public void initialize() {

        daftarTempat = tempatService.bacaData();
        daftarRiwayat = riwayatService.bacaData();

        pilihanLayanan.getItems().addAll(
                "Fotocopy Hitam Putih",
                "Fotocopy Warna",
                "Cetak Dokumen"
        );

        // Mengatur efek tombol
        aturEfekMenu(navBeranda);
        aturEfekMenu(navTempat);
        aturEfekMenu(navHitung);
        aturEfekMenu(navRiwayat);

        aturEfekTombol(tombolMulaiHitung);
        aturEfekTombol(tombolHitungBiaya);

        // Mengatur tampilan input
        pilihanTempat.setStyle(
                "-fx-background-color: #FFF5F8;"
                + "-fx-border-color: #E8C9D5;"
                + "-fx-border-radius: 9px;"
                + "-fx-background-radius: 9px;"
                + "-fx-padding: 7px;"
        );

        pilihanLayanan.setStyle(
                "-fx-background-color: #FFF5F8;"
                + "-fx-border-color: #E8C9D5;"
                + "-fx-border-radius: 9px;"
                + "-fx-background-radius: 9px;"
                + "-fx-padding: 7px;"
        );

        jumlahLembar.setStyle(
                "-fx-background-color: #FFF5F8;"
                + "-fx-border-color: #E8C9D5;"
                + "-fx-border-radius: 9px;"
                + "-fx-background-radius: 9px;"
                + "-fx-padding: 10px;"
        );

        tampilkanPilihanTempat();
        tampilkanDaftarTempat();
        tampilkanDaftarRiwayat();

        bukaBeranda();
    }

    // Mengatur efek tombol navigasi
    private void aturEfekMenu(Button tombol) {

        tombol.setStyle(NAV_NORMAL);

        tombol.setOnMouseEntered(event -> {
            if (tombol != menuAktif) {
                tombol.setStyle(NAV_HOVER);
            }
        });

        tombol.setOnMouseExited(event -> {
            if (tombol != menuAktif) {
                tombol.setStyle(NAV_NORMAL);
            }
        });

        tombol.setOnMousePressed(event -> {
            tombol.setStyle(NAV_PRESSED);
        });

        tombol.setOnMouseReleased(event -> {
            if (tombol == menuAktif) {
                tombol.setStyle(NAV_AKTIF);
            } else {
                tombol.setStyle(NAV_HOVER);
            }
        });
    }

    // Mengatur menu yang sedang aktif
    private void aturMenuAktif(Button tombol) {

        menuAktif = tombol;

        navBeranda.setStyle(NAV_NORMAL);
        navTempat.setStyle(NAV_NORMAL);
        navHitung.setStyle(NAV_NORMAL);
        navRiwayat.setStyle(NAV_NORMAL);

        menuAktif.setStyle(NAV_AKTIF);
    }

    // Mengatur efek tombol utama
    private void aturEfekTombol(Button tombol) {

        String normal =
                "-fx-background-color: #F5C6D4;"
                + "-fx-text-fill: #9D526D;"
                + "-fx-font-size: 14px;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 12px 20px;"
                + "-fx-background-radius: 10px;"
                + "-fx-cursor: hand;";

        String hover =
                "-fx-background-color: #EFAFC3;"
                + "-fx-text-fill: white;"
                + "-fx-font-size: 14px;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 12px 20px;"
                + "-fx-background-radius: 10px;"
                + "-fx-cursor: hand;";

        String pressed =
                "-fx-background-color: #D985A3;"
                + "-fx-text-fill: white;"
                + "-fx-font-size: 14px;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 12px 20px;"
                + "-fx-background-radius: 10px;"
                + "-fx-cursor: hand;";

        tombol.setStyle(normal);

        tombol.setOnMouseEntered(event -> tombol.setStyle(hover));
        tombol.setOnMouseExited(event -> tombol.setStyle(normal));
        tombol.setOnMousePressed(event -> tombol.setStyle(pressed));
        tombol.setOnMouseReleased(event -> tombol.setStyle(hover));
    }

    // Mengisi pilihan tempat dari CSV
    private void tampilkanPilihanTempat() {

        pilihanTempat.getItems().clear();

        for (TempatFotocopy tempat : daftarTempat) {
            pilihanTempat.getItems().add(tempat.getNama());
        }
    }

    // Menampilkan daftar tempat fotocopy
    private void tampilkanDaftarTempat() {

        halamanTempat.getChildren().remove(
                2, halamanTempat.getChildren().size()
        );

        int nomor = 0;

        for (TempatFotocopy tempat : daftarTempat) {

            VBox kartu = new VBox(10);
            kartu.setMaxWidth(750);
            kartu.setStyle(
                    "-fx-background-color: #FFFFFF;"
                    + "-fx-background-radius: 15px;"
                    + "-fx-border-color: #EBD8E1;"
                    + "-fx-border-radius: 15px;"
                    + "-fx-padding: 20px;"
            );

            // Warna kartu dibuat bergantian
            if (nomor % 2 == 1) {
                kartu.setStyle(
                        "-fx-background-color: #FFF0F5;"
                        + "-fx-background-radius: 15px;"
                        + "-fx-border-color: #EBD8E1;"
                        + "-fx-border-radius: 15px;"
                        + "-fx-padding: 20px;"
                );
            }

            kartu.setOnMouseEntered(event -> {
                kartu.setStyle(
                        "-fx-background-color: #FCE8EF;"
                        + "-fx-background-radius: 15px;"
                        + "-fx-border-color: #E9B7C9;"
                        + "-fx-border-radius: 15px;"
                        + "-fx-padding: 20px;"
                );
            });

            final int nomorKartu = nomor;

            kartu.setOnMouseExited(event -> {
                if (nomorKartu % 2 == 0) {
                    kartu.setStyle(
                            "-fx-background-color: #FFFFFF;"
                            + "-fx-background-radius: 15px;"
                            + "-fx-border-color: #EBD8E1;"
                            + "-fx-border-radius: 15px;"
                            + "-fx-padding: 20px;"
                    );
                } else {
                    kartu.setStyle(
                            "-fx-background-color: #FFF0F5;"
                            + "-fx-background-radius: 15px;"
                            + "-fx-border-color: #EBD8E1;"
                            + "-fx-border-radius: 15px;"
                            + "-fx-padding: 20px;"
                    );
                }
            });

            Label nama = new Label(tempat.getNama());
            nama.setStyle(
                    "-fx-font-size: 19px;"
                    + "-fx-font-weight: bold;"
                    + "-fx-text-fill: #477DA8;"
            );

            Label alamat = new Label(
                    "Lokasi: " + tempat.getAlamat()
            );

            Label kontak = new Label(
                    "Kontak: " + tempat.getKontak()
            );

            Label judulHarga = new Label("Daftar Harga");
            judulHarga.setStyle(
                    "-fx-font-size: 14px;"
                    + "-fx-font-weight: bold;"
                    + "-fx-text-fill: #C46F8B;"
            );

            Label hitamPutih = new Label(
                    "Fotocopy Hitam Putih: Rp"
                    + tempat.getHargaHitamPutih() + " / lembar"
            );

            Label warna = new Label(
                    "Fotocopy Warna: Rp"
                    + tempat.getHargaWarna() + " / lembar"
            );

            Label cetak = new Label(
                    "Cetak Dokumen: Rp"
                    + tempat.getHargaCetak() + " / lembar"
            );

            kartu.getChildren().addAll(
                    nama,
                    alamat,
                    kontak,
                    new Separator(),
                    judulHarga,
                    hitamPutih,
                    warna,
                    cetak
            );

            halamanTempat.getChildren().add(kartu);
            nomor++;
        }
    }

    // Menampilkan riwayat perhitungan
    private void tampilkanDaftarRiwayat() {

        halamanRiwayat.getChildren().remove(
                2, halamanRiwayat.getChildren().size()
        );

        daftarRiwayat = riwayatService.bacaData();

        if (daftarRiwayat.isEmpty()) {

            pesanRiwayat.setText(
                    "Belum ada riwayat perhitungan."
            );

            pesanRiwayat.setVisible(true);
            pesanRiwayat.setManaged(true);

        } else {

            pesanRiwayat.setVisible(false);
            pesanRiwayat.setManaged(false);

            for (int i = 0; i < daftarRiwayat.size(); i++) {

                RiwayatPerhitungan riwayat = daftarRiwayat.get(i);

                VBox kartu = new VBox(8);

                kartu.setStyle(
                        "-fx-background-color: #EAF4FF;"
                        + "-fx-background-radius: 14px;"
                        + "-fx-border-color: #D5E5F4;"
                        + "-fx-border-radius: 14px;"
                        + "-fx-padding: 18px;"
                );

                Label tanggal = new Label(
                        "Tanggal: " + riwayat.getTanggal()
                );

                Label tempat = new Label(
                        "Tempat: " + riwayat.getNamaTempat()
                );

                Label layanan = new Label(
                        "Layanan: " + riwayat.getLayanan()
                );

                Label jumlah = new Label(
                        "Jumlah: " + riwayat.getJumlahLembar()
                        + " lembar"
                );

                Label total = new Label(
                        "Total: Rp" + String.format(
                                Locale.forLanguageTag("id-ID"),
                                "%,d",
                                riwayat.getTotalBiaya()
                        )
                );

                total.setStyle(
                        "-fx-font-weight: bold;"
                        + "-fx-text-fill: #477DA8;"
                        + "-fx-font-size: 15px;"
                );

                Button tombolHapus = new Button("Hapus");
                tombolHapus.setStyle(
                        "-fx-background-color: #F5C6D4;"
                        + "-fx-text-fill: #9D526D;"
                        + "-fx-background-radius: 8px;"
                        + "-fx-cursor: hand;"
                );

                tombolHapus.setOnMouseEntered(event ->
                        tombolHapus.setStyle(
                                "-fx-background-color: #E99EB7;"
                                + "-fx-text-fill: white;"
                                + "-fx-background-radius: 8px;"
                                + "-fx-cursor: hand;"
                        )
                );

                tombolHapus.setOnMouseExited(event ->
                        tombolHapus.setStyle(
                                "-fx-background-color: #F5C6D4;"
                                + "-fx-text-fill: #9D526D;"
                                + "-fx-background-radius: 8px;"
                                + "-fx-cursor: hand;"
                        )
                );

                final int nomorRiwayat = i;

                tombolHapus.setOnAction(event -> {
                    hapusSatuRiwayat(nomorRiwayat);
                });

                HBox bagianBawah = new HBox(tombolHapus);
                bagianBawah.setAlignment(Pos.CENTER_RIGHT);

                kartu.getChildren().addAll(
                        tanggal,
                        tempat,
                        layanan,
                        jumlah,
                        total,
                        bagianBawah
                );

                halamanRiwayat.getChildren().add(kartu);
            }
        }

        Button tombolHapusSemua = new Button(
                "Hapus Semua Riwayat"
        );

        tombolHapusSemua.setStyle(
                "-fx-background-color: #F5C6D4;"
                + "-fx-text-fill: #9D526D;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 9px;"
                + "-fx-padding: 10px 16px;"
                + "-fx-cursor: hand;"
        );

        tombolHapusSemua.setOnMouseEntered(event ->
                tombolHapusSemua.setStyle(
                        "-fx-background-color: #E99EB7;"
                        + "-fx-text-fill: white;"
                        + "-fx-font-weight: bold;"
                        + "-fx-background-radius: 9px;"
                        + "-fx-padding: 10px 16px;"
                        + "-fx-cursor: hand;"
                )
        );

        tombolHapusSemua.setOnMouseExited(event ->
                tombolHapusSemua.setStyle(
                        "-fx-background-color: #F5C6D4;"
                        + "-fx-text-fill: #9D526D;"
                        + "-fx-font-weight: bold;"
                        + "-fx-background-radius: 9px;"
                        + "-fx-padding: 10px 16px;"
                        + "-fx-cursor: hand;"
                )
        );

        tombolHapusSemua.setOnAction(event -> hapusRiwayat());

        halamanRiwayat.getChildren().add(tombolHapusSemua);
    }

    // Mengatur perpindahan halaman
    private void tampilkanHalaman(Node halamanDipilih) {

        halamanBeranda.setVisible(false);
        halamanBeranda.setManaged(false);

        scrollTempat.setVisible(false);
        scrollTempat.setManaged(false);

        scrollHitung.setVisible(false);
        scrollHitung.setManaged(false);

        scrollRiwayat.setVisible(false);
        scrollRiwayat.setManaged(false);

        halamanDipilih.setVisible(true);
        halamanDipilih.setManaged(true);
    }

    // Membuka halaman beranda
    @FXML
    private void bukaBeranda() {
        tampilkanHalaman(halamanBeranda);
        aturMenuAktif(navBeranda);
    }

    // Membuka halaman daftar tempat
    @FXML
    private void bukaTempat() {
        tampilkanHalaman(scrollTempat);
        aturMenuAktif(navTempat);
    }

    // Membuka halaman hitung biaya
    @FXML
    private void bukaHitung() {
        tampilkanHalaman(scrollHitung);
        aturMenuAktif(navHitung);
    }

    // Membuka halaman riwayat
    @FXML
    private void bukaRiwayat() {
        tampilkanDaftarRiwayat();
        tampilkanHalaman(scrollRiwayat);
        aturMenuAktif(navRiwayat);
    }

    // Menghitung biaya fotocopy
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

            TempatFotocopy tempatDipilih = null;

            for (TempatFotocopy tempat : daftarTempat) {

                if (tempat.getNama().equals(
                        pilihanTempat.getValue())) {

                    tempatDipilih = tempat;
                    break;
                }
            }

            if (tempatDipilih == null) {

                tampilkanAlert(
                        Alert.AlertType.ERROR,
                        "Tempat Tidak Ditemukan",
                        "Data tempat fotocopy tidak ditemukan."
                );

                return;
            }

            String layanan = pilihanLayanan.getValue();

            int harga;
            long total;

            try {
                harga = perhitunganService.ambilHarga(tempatDipilih, layanan);
                total = perhitunganService.hitungTotal(harga, jumlah);

            } catch (IllegalArgumentException e) {
                tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Perhitungan Tidak Valid",
                    e.getMessage()
                );
                return;
            }

            String totalRupiah = "Rp" + String.format(
                    Locale.forLanguageTag("id-ID"),
                    "%,d",
                    total
            );

            // Menampilkan hasil perhitungan
            hasilTempat.setText(tempatDipilih.getNama());
            hasilLayanan.setText(layanan);
            hasilJumlah.setText(jumlah + " lembar");
            hasilTotal.setText(totalRupiah);

            // Membuat tanggal perhitungan
            String tanggal = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern(
                            "dd-MM-yyyy HH:mm"
                    )
            );

            // Membuat data riwayat
            RiwayatPerhitungan riwayat =
                    new RiwayatPerhitungan(
                            tanggal,
                            tempatDipilih.getNama(),
                            layanan,
                            jumlah,
                            harga,
                            total
                    );

            // Menyimpan riwayat ke CSV
            riwayatService.tambahRiwayat(riwayat);

            tampilkanDaftarRiwayat();

            tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Perhitungan Berhasil",
                    "Total biaya: " + totalRupiah
                    + "\nRiwayat berhasil disimpan."
            );

        } catch (NumberFormatException e) {

            tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Input Tidak Valid",
                    "Jumlah lembar harus diisi menggunakan angka."
            );
        }
    }

    // Menghapus satu riwayat
    private void hapusSatuRiwayat(int index) {

        riwayatService.hapusRiwayat(index);

        tampilkanDaftarRiwayat();
    }

    // Menghapus seluruh riwayat
    @FXML
    private void hapusRiwayat() {

        riwayatService.simpanData(
                new ArrayList<RiwayatPerhitungan>()
        );

        tampilkanDaftarRiwayat();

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