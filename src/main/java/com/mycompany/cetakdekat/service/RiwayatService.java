package com.mycompany.cetakdekat.service;

import com.mycompany.cetakdekat.model.RiwayatPerhitungan;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Class RiwayatService digunakan untuk mengelola data riwayat
 * perhitungan biaya fotocopy dan menyimpan datanya ke file CSV.
 *
 * @author Rahmanayra Falisha A
 */
public class RiwayatService {

    private final String namaFile;

    /**
     * Constructor default dengan lokasi file CSV bawaan.
     */
    public RiwayatService() {
        this("data/riwayat_perhitungan.csv");
    }

    /**
     * Constructor untuk menentukan lokasi file CSV.
     *
     * @param namaFile lokasi dan nama file CSV yang digunakan
     */
    public RiwayatService(String namaFile) {
        this.namaFile = namaFile;
    }

    /**
     * Membaca seluruh data riwayat perhitungan dari file CSV.
     *
     * @return daftar riwayat perhitungan yang berhasil dibaca
     */
    public ArrayList<RiwayatPerhitungan> bacaData() {

        ArrayList<RiwayatPerhitungan> daftarRiwayat = new ArrayList<>();

        File file = new File(namaFile);

        if (!file.exists()) {
            return daftarRiwayat;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            String baris;
            reader.readLine();

            while ((baris = reader.readLine()) != null) {

                String[] data = baris.split(",", -1);

                if (data.length == 6) {

                    RiwayatPerhitungan riwayat = new RiwayatPerhitungan(
                            data[0],
                            data[1],
                            data[2],
                            Integer.parseInt(data[3]),
                            Integer.parseInt(data[4]),
                            Long.parseLong(data[5])
                    );

                    daftarRiwayat.add(riwayat);
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Gagal membaca riwayat: " + e.getMessage());
        }

        return daftarRiwayat;
    }

    /**
     * Menyimpan seluruh data riwayat perhitungan ke file CSV.
     *
     * @param daftarRiwayat daftar riwayat yang akan disimpan
     */
    public void simpanData(ArrayList<RiwayatPerhitungan> daftarRiwayat) {

        File file = new File(namaFile);
        File folder = file.getParentFile();

        if (folder != null && !folder.exists()) {
            folder.mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(file))) {

            writer.write("tanggal,namaTempat,layanan,jumlahLembar,hargaPerLembar,totalBiaya");
            writer.newLine();

            for (RiwayatPerhitungan riwayat : daftarRiwayat) {

                writer.write(
                        riwayat.getTanggal() + ","
                        + riwayat.getNamaTempat() + ","
                        + riwayat.getLayanan() + ","
                        + riwayat.getJumlahLembar() + ","
                        + riwayat.getHargaPerLembar() + ","
                        + riwayat.getTotalBiaya()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Gagal menyimpan riwayat: " + e.getMessage());
        }
    }

    /**
     * Menambahkan data riwayat perhitungan baru ke dalam file CSV.
     *
     * @param riwayat data riwayat perhitungan yang akan ditambahkan
     */
    public void tambahRiwayat(RiwayatPerhitungan riwayat) {

        ArrayList<RiwayatPerhitungan> daftarRiwayat = bacaData();

        daftarRiwayat.add(riwayat);

        simpanData(daftarRiwayat);
    }

    /**
     * Menghapus data riwayat perhitungan berdasarkan nomor urut.
     *
     * @param indeks posisi riwayat yang akan dihapus dalam daftar
     */
    public void hapusRiwayat(int indeks) {

        ArrayList<RiwayatPerhitungan> daftarRiwayat = bacaData();

        if (indeks >= 0 && indeks < daftarRiwayat.size()) {

            daftarRiwayat.remove(indeks);

            simpanData(daftarRiwayat);
        }
    }
}