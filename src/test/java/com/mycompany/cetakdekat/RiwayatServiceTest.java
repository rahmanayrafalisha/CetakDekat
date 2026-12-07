package com.mycompany.cetakdekat;

import com.mycompany.cetakdekat.model.RiwayatPerhitungan;
import com.mycompany.cetakdekat.service.RiwayatService;
import java.nio.file.Path;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.*;

public class RiwayatServiceTest {

    @TempDir
    Path folderSementara;

    // Membuat contoh riwayat untuk pengujian
    private RiwayatPerhitungan buatRiwayat() {
        return new RiwayatPerhitungan(
                "07-12-2026",
                "Fotocopy A",
                "Hitam Putih",
                10,
                200,
                2000L
        );
    }

    // Pengujian membaca CSV yang belum tersedia
    @Test
    public void testBacaDataKosong() {

        RiwayatService service = new RiwayatService(
                folderSementara.resolve("kosong.csv").toString()
        );

        assertTrue(service.bacaData().isEmpty());
    }

    // Pengujian menyimpan dan membaca riwayat
    @Test
    public void testSimpanDanBacaData() {

        RiwayatService service = new RiwayatService(
                folderSementara.resolve("riwayat.csv").toString()
        );

        ArrayList<RiwayatPerhitungan> daftar = new ArrayList<>();
        daftar.add(buatRiwayat());

        service.simpanData(daftar);

        ArrayList<RiwayatPerhitungan> hasil = service.bacaData();

        assertEquals(1, hasil.size());
        assertEquals("Fotocopy A", hasil.get(0).getNamaTempat());
        assertEquals("Hitam Putih", hasil.get(0).getLayanan());
        assertEquals(10, hasil.get(0).getJumlahLembar());
        assertEquals(2000L, hasil.get(0).getTotalBiaya());
    }

    // Pengujian menambahkan riwayat
    @Test
    public void testTambahRiwayat() {

        RiwayatService service = new RiwayatService(
                folderSementara.resolve("tambah.csv").toString()
        );

        service.tambahRiwayat(buatRiwayat());

        ArrayList<RiwayatPerhitungan> hasil = service.bacaData();

        assertEquals(1, hasil.size());
        assertEquals("Fotocopy A", hasil.get(0).getNamaTempat());
    }

    // Pengujian menghapus riwayat
    @Test
    public void testHapusRiwayat() {

        RiwayatService service = new RiwayatService(
                folderSementara.resolve("hapus.csv").toString()
        );

        service.tambahRiwayat(buatRiwayat());

        service.hapusRiwayat(0);

        assertTrue(service.bacaData().isEmpty());
    }

    // Pengujian indeks penghapusan yang tidak valid
    @Test
    public void testHapusRiwayatIndeksTidakValid() {

        RiwayatService service = new RiwayatService(
                folderSementara.resolve("hapus_invalid.csv").toString()
        );

        service.tambahRiwayat(buatRiwayat());

        service.hapusRiwayat(5);

        assertEquals(1, service.bacaData().size());
        assertEquals("Fotocopy A",
                service.bacaData().get(0).getNamaTempat());
    }
}