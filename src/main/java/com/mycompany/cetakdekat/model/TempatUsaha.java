package com.mycompany.cetakdekat.model;

/**
 * Class TempatUsaha digunakan untuk menyimpan data dasar
 * tempat usaha, seperti nama, alamat, dan kontak.
 *
 * @author Rahmanayra Falisha A
 */
public class TempatUsaha {

    private String nama;
    private String alamat;
    private String kontak;

    /**
     * Membuat objek tempat usaha baru.
     *
     * @param nama nama tempat usaha
     * @param alamat alamat tempat usaha
     * @param kontak informasi kontak tempat usaha
     */
    public TempatUsaha(String nama, String alamat, String kontak) {
        this.nama = nama;
        this.alamat = alamat;
        this.kontak = kontak;
    }

    /**
     * Mengambil nama tempat usaha.
     *
     * @return nama tempat usaha
     */
    public String getNama() {
        return nama;
    }

    /**
     * Mengubah nama tempat usaha.
     *
     * @param nama nama baru tempat usaha
     */
    public void setNama(String nama) {
        this.nama = nama;
    }

    /**
     * Mengambil alamat tempat usaha.
     *
     * @return alamat tempat usaha
     */
    public String getAlamat() {
        return alamat;
    }

    /**
     * Mengubah alamat tempat usaha.
     *
     * @param alamat alamat baru tempat usaha
     */
    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    /**
     * Mengambil kontak tempat usaha.
     *
     * @return kontak tempat usaha
     */
    public String getKontak() {
        return kontak;
    }

    /**
     * Mengubah kontak tempat usaha.
     *
     * @param kontak kontak baru tempat usaha
     */
    public void setKontak(String kontak) {
        this.kontak = kontak;
    }
}