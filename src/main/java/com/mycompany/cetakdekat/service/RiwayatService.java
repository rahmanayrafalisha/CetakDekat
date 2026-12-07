package com.mycompany.cetakdekat.service;

import com.mycompany.cetakdekat.model.RiwayatPerhitungan;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class RiwayatService {

    private final String namaFile;

    public RiwayatService() {
        this("data/riwayat_perhitungan.csv");
    }

    // Constructor untuk menentukan lokasi file CSV
    public RiwayatService(String namaFile) {
        this.namaFile = namaFile;
    }

    // Membaca riwayat perhitungan dari CSV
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

    // Menyimpan seluruh riwayat ke CSV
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

    // Menambahkan riwayat perhitungan
    public void tambahRiwayat(RiwayatPerhitungan riwayat) {

        ArrayList<RiwayatPerhitungan> daftarRiwayat = bacaData();

        daftarRiwayat.add(riwayat);

        simpanData(daftarRiwayat);
    }

    // Menghapus riwayat berdasarkan nomor urut
    public void hapusRiwayat(int indeks) {

        ArrayList<RiwayatPerhitungan> daftarRiwayat = bacaData();

        if (indeks >= 0 && indeks < daftarRiwayat.size()) {

            daftarRiwayat.remove(indeks);

            simpanData(daftarRiwayat);
        }
    }
}