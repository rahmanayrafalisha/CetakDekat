package com.mycompany.cetakdekat.service;

import com.mycompany.cetakdekat.model.TempatFotocopy;
/**
 * Service untuk mengatur proses perhitungan biaya fotocopy.
 *
 * @author Rahmanayra Falisha A
 */
public class PerhitunganService {

    /**
     * Mengambil harga berdasarkan jenis layanan.
     *
     * @param tempat tempat fotocopy yang dipilih
     * @param layanan jenis layanan yang dipilih
     * @return harga per lembar
     */
    public int ambilHarga(TempatFotocopy tempat, String layanan) {

        if (tempat == null || layanan == null) {
            throw new IllegalArgumentException("Tempat dan layanan harus dipilih.");
        }

        switch (layanan) {
            case "Fotocopy Hitam Putih":
                return tempat.getHargaHitamPutih();

            case "Fotocopy Warna":
                return tempat.getHargaWarna();

            case "Cetak Dokumen":
                return tempat.getHargaCetak();

            default:
                throw new IllegalArgumentException("Jenis layanan tidak dikenal.");
        }
    }

    /**
     * Menghitung total biaya berdasarkan harga dan jumlah lembar.
     *
     * @param harga harga per lembar
     * @param jumlahLembar jumlah lembar yang dihitung
     * @return total biaya
     */
    public long hitungTotal(int harga, int jumlahLembar) {

        if (harga < 0) {
            throw new IllegalArgumentException("Harga tidak boleh negatif.");
        }

        if (jumlahLembar <= 0) {
            throw new IllegalArgumentException("Jumlah lembar harus lebih dari 0.");
        }

        return (long) harga * jumlahLembar;
    }
}