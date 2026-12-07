package com.mycompany.cetakdekat.model;

/**
 * Class RiwayatPerhitungan digunakan untuk menyimpan
 * data hasil perhitungan biaya fotocopy.
 *
 * @author Rahmanayra Falisha A
 */
public class RiwayatPerhitungan {

    private String tanggal;
    private String namaTempat;
    private String layanan;
    private int jumlahLembar;
    private int hargaPerLembar;
    private long totalBiaya;

    /**
     * Membuat objek riwayat perhitungan baru.
     *
     * @param tanggal tanggal perhitungan dilakukan
     * @param namaTempat nama tempat fotocopy yang dipilih
     * @param layanan jenis layanan yang digunakan
     * @param jumlahLembar jumlah lembar yang dihitung
     * @param hargaPerLembar harga setiap lembar
     * @param totalBiaya total biaya perhitungan
     */
    public RiwayatPerhitungan(String tanggal, String namaTempat,
            String layanan, int jumlahLembar,
            int hargaPerLembar, long totalBiaya) {

        this.tanggal = tanggal;
        this.namaTempat = namaTempat;
        this.layanan = layanan;
        this.jumlahLembar = jumlahLembar;
        this.hargaPerLembar = hargaPerLembar;
        this.totalBiaya = totalBiaya;
    }

    /**
     * Mengambil tanggal perhitungan.
     *
     * @return tanggal perhitungan
     */
    public String getTanggal() {
        return tanggal;
    }

    /**
     * Mengubah tanggal perhitungan.
     *
     * @param tanggal tanggal perhitungan yang baru
     */
    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    /**
     * Mengambil nama tempat fotocopy.
     *
     * @return nama tempat fotocopy
     */
    public String getNamaTempat() {
        return namaTempat;
    }

    /**
     * Mengubah nama tempat fotocopy.
     *
     * @param namaTempat nama tempat fotocopy yang baru
     */
    public void setNamaTempat(String namaTempat) {
        this.namaTempat = namaTempat;
    }

    /**
     * Mengambil jenis layanan.
     *
     * @return jenis layanan yang digunakan
     */
    public String getLayanan() {
        return layanan;
    }

    /**
     * Mengubah jenis layanan.
     *
     * @param layanan jenis layanan yang baru
     */
    public void setLayanan(String layanan) {
        this.layanan = layanan;
    }

    /**
     * Mengambil jumlah lembar.
     *
     * @return jumlah lembar yang dihitung
     */
    public int getJumlahLembar() {
        return jumlahLembar;
    }

    /**
     * Mengubah jumlah lembar.
     *
     * @param jumlahLembar jumlah lembar yang baru
     */
    public void setJumlahLembar(int jumlahLembar) {
        this.jumlahLembar = jumlahLembar;
    }

    /**
     * Mengambil harga per lembar.
     *
     * @return harga setiap lembar
     */
    public int getHargaPerLembar() {
        return hargaPerLembar;
    }

    /**
     * Mengubah harga per lembar.
     *
     * @param hargaPerLembar harga per lembar yang baru
     */
    public void setHargaPerLembar(int hargaPerLembar) {
        this.hargaPerLembar = hargaPerLembar;
    }

    /**
     * Mengambil total biaya perhitungan.
     *
     * @return total biaya
     */
    public long getTotalBiaya() {
        return totalBiaya;
    }

    /**
     * Mengubah total biaya perhitungan.
     *
     * @param totalBiaya total biaya yang baru
     */
    public void setTotalBiaya(long totalBiaya) {
        this.totalBiaya = totalBiaya;
    }
}