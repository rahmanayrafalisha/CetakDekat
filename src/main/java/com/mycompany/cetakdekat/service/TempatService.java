package com.mycompany.cetakdekat.service;

import com.mycompany.cetakdekat.model.TempatFotocopy;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class TempatService {

    private final String namaFile;

    public TempatService() {
        this("data/tempat_fotocopy.csv");
    }

    // Constructor untuk menentukan lokasi file CSV
    public TempatService(String namaFile) {
        this.namaFile = namaFile;
    }

    // Membaca seluruh data tempat fotocopy dari CSV
    public ArrayList<TempatFotocopy> bacaData() {

        ArrayList<TempatFotocopy> daftarTempat = new ArrayList<>();

        File file = new File(namaFile);

        if (!file.exists()) {
            return daftarTempat;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            String baris;

            reader.readLine();

            while ((baris = reader.readLine()) != null) {

                String[] data = baris.split(",", -1);

                if (data.length == 6) {

                    TempatFotocopy tempat = new TempatFotocopy(
                            data[0],
                            data[1],
                            data[2],
                            Integer.parseInt(data[3]),
                            Integer.parseInt(data[4]),
                            Integer.parseInt(data[5])
                    );

                    daftarTempat.add(tempat);
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Gagal membaca data: " + e.getMessage());
        }

        return daftarTempat;
    }

    // Menyimpan seluruh data tempat fotocopy ke CSV
    public void simpanData(ArrayList<TempatFotocopy> daftarTempat) {

        File file = new File(namaFile);
        File folder = file.getParentFile();

        if (folder != null && !folder.exists()) {
            folder.mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(file))) {

            writer.write("nama,alamat,kontak,hargaHitamPutih,hargaWarna,hargaCetak");
            writer.newLine();

            for (TempatFotocopy tempat : daftarTempat) {

                writer.write(
                        tempat.getNama() + ","
                        + tempat.getAlamat() + ","
                        + tempat.getKontak() + ","
                        + tempat.getHargaHitamPutih() + ","
                        + tempat.getHargaWarna() + ","
                        + tempat.getHargaCetak()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    // Menambahkan tempat fotocopy
    public void tambahTempat(TempatFotocopy tempat) {

        ArrayList<TempatFotocopy> daftarTempat = bacaData();

        daftarTempat.add(tempat);

        simpanData(daftarTempat);
    }

    // Mengubah data tempat fotocopy berdasarkan nomor urut
    public void ubahTempat(int indeks, TempatFotocopy tempatBaru) {

        ArrayList<TempatFotocopy> daftarTempat = bacaData();

        if (indeks >= 0 && indeks < daftarTempat.size()) {

            daftarTempat.set(indeks, tempatBaru);

            simpanData(daftarTempat);
        }
    }

    // Menghapus tempat fotocopy berdasarkan nomor urut
    public void hapusTempat(int indeks) {

        ArrayList<TempatFotocopy> daftarTempat = bacaData();

        if (indeks >= 0 && indeks < daftarTempat.size()) {

            daftarTempat.remove(indeks);

            simpanData(daftarTempat);
        }
    }
}