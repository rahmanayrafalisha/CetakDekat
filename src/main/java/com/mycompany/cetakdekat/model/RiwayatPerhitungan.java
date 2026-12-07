package com.mycompany.cetakdekat.model;

public class RiwayatPerhitungan {

    private String tanggal;
    private String namaTempat;
    private String layanan;
    private int jumlahLembar;
    private int hargaPerLembar;
    private long totalBiaya;

    // Constructor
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

    // Getter dan Setter
    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public String getNamaTempat() {
        return namaTempat;
    }

    public void setNamaTempat(String namaTempat) {
        this.namaTempat = namaTempat;
    }

    public String getLayanan() {
        return layanan;
    }

    public void setLayanan(String layanan) {
        this.layanan = layanan;
    }

    public int getJumlahLembar() {
        return jumlahLembar;
    }

    public void setJumlahLembar(int jumlahLembar) {
        this.jumlahLembar = jumlahLembar;
    }

    public int getHargaPerLembar() {
        return hargaPerLembar;
    }

    public void setHargaPerLembar(int hargaPerLembar) {
        this.hargaPerLembar = hargaPerLembar;
    }

    public long getTotalBiaya() {
        return totalBiaya;
    }

    public void setTotalBiaya(long totalBiaya) {
        this.totalBiaya = totalBiaya;
    }
}