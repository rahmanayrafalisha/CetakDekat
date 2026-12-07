package com.mycompany.cetakdekat.model;

/**
 * Class TempatFotocopy merupakan turunan dari TempatUsaha.
 * Class ini menyimpan informasi harga layanan fotocopy.
 *
 * @author Rahmanayra Falisha A
 */
public class TempatFotocopy extends TempatUsaha {

    private int hargaHitamPutih;
    private int hargaWarna;
    private int hargaCetak;

    /**
     * Membuat objek tempat fotocopy baru.
     *
     * @param nama nama tempat fotocopy
     * @param alamat alamat tempat fotocopy
     * @param kontak informasi kontak tempat fotocopy
     * @param hargaHitamPutih harga layanan fotocopy hitam putih
     * @param hargaWarna harga layanan fotocopy warna
     * @param hargaCetak harga layanan cetak dokumen
     */
    public TempatFotocopy(String nama, String alamat, String kontak,
                          int hargaHitamPutih, int hargaWarna,
                          int hargaCetak) {

        super(nama, alamat, kontak);

        this.hargaHitamPutih = hargaHitamPutih;
        this.hargaWarna = hargaWarna;
        this.hargaCetak = hargaCetak;
    }

    /**
     * Mengambil harga fotocopy hitam putih.
     *
     * @return harga fotocopy hitam putih
     */
    public int getHargaHitamPutih() {
        return hargaHitamPutih;
    }

    /**
     * Mengubah harga fotocopy hitam putih.
     *
     * @param hargaHitamPutih harga baru fotocopy hitam putih
     */
    public void setHargaHitamPutih(int hargaHitamPutih) {
        this.hargaHitamPutih = hargaHitamPutih;
    }

    /**
     * Mengambil harga fotocopy warna.
     *
     * @return harga fotocopy warna
     */
    public int getHargaWarna() {
        return hargaWarna;
    }

    /**
     * Mengubah harga fotocopy warna.
     *
     * @param hargaWarna harga baru fotocopy warna
     */
    public void setHargaWarna(int hargaWarna) {
        this.hargaWarna = hargaWarna;
    }

    /**
     * Mengambil harga layanan cetak dokumen.
     *
     * @return harga cetak dokumen
     */
    public int getHargaCetak() {
        return hargaCetak;
    }

    /**
     * Mengubah harga layanan cetak dokumen.
     *
     * @param hargaCetak harga baru cetak dokumen
     */
    public void setHargaCetak(int hargaCetak) {
        this.hargaCetak = hargaCetak;
    }
}