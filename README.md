# CetakDekat

CetakDekat merupakan aplikasi berbasis JavaFX yang membantu pengguna mencari tempat fotocopy di sekitar Universitas Lampung dan menghitung perkiraan biaya layanan fotocopy.

## Fitur Aplikasi

- Menampilkan daftar tempat fotocopy.
- Menampilkan informasi dan harga layanan fotocopy.
- Menampilkan rekomendasi harga.
- Menghitung biaya berdasarkan jenis layanan dan jumlah lembar.
- Menampilkan hasil perhitungan biaya.
- Menyimpan dan menampilkan riwayat perhitungan.
- Menghapus riwayat perhitungan.
- Menyimpan data menggunakan file CSV.

## Teknologi yang Digunakan

- Java
- JavaFX
- Maven
- FXML
- CSV
- JUnit 5

## Struktur Program

Program menggunakan konsep Model-View-Controller (MVC) dengan pembagian sebagai berikut:

### Model
Mengelola struktur data aplikasi, seperti:
- TempatUsaha
- TempatFotocopy
- RiwayatPerhitungan

### View
Menampilkan antarmuka aplikasi menggunakan JavaFX dan FXML.

### Controller
Mengatur interaksi pengguna, navigasi halaman, validasi input, serta menghubungkan tampilan dengan Service.

### Service
Mengelola proses pengolahan data, penyimpanan CSV, dan perhitungan biaya.

## Struktur Folder

```text
src
├── main
│   ├── java
│   │   └── com.mycompany.cetakdekat
│   │       ├── model
│   │       ├── service
│   │       └── PrimaryController.java
│   └── resources
│       └── com.mycompany.cetakdekat
│           ├── primary.fxml
│           └── secondary.fxml
└── test
    └── java
        └── com.mycompany.cetakdekat
```

## Cara Menjalankan Aplikasi

1. Clone repository CetakDekat.
2. Buka project menggunakan NetBeans.
3. Pastikan dependency Maven berhasil dimuat.
4. Jalankan aplikasi menggunakan perintah:

```bash
mvn clean javafx:run
```

## Cara Menjalankan Pengujian

Pengujian dilakukan menggunakan JUnit 5.

Jalankan seluruh unit test dengan perintah:

```bash
mvn test
```

Pengujian mencakup proses pengelolaan data tempat fotocopy, pengelolaan riwayat, dan perhitungan biaya.

## Penyimpanan Data

Data aplikasi disimpan menggunakan file CSV sehingga data dapat dibaca dan digunakan kembali ketika aplikasi dijalankan.