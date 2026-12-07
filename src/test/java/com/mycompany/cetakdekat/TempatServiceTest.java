package com.mycompany.cetakdekat;

import com.mycompany.cetakdekat.model.TempatFotocopy;
import com.mycompany.cetakdekat.service.TempatService;
import java.nio.file.Path;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.*;

public class TempatServiceTest {

    @TempDir
    Path folderSementara;

    // Membuat objek tempat fotocopy untuk pengujian
    private TempatFotocopy buatTempat() {
        return new TempatFotocopy(
                "Fotocopy A",
                "Sekitar Unila",
                "08123456789",
                200,
                500,
                300
        );
    }

    // Pengujian membaca CSV yang belum tersedia
    @Test
    public void testBacaDataKosong() {

        TempatService service = new TempatService(
                folderSementara.resolve("kosong.csv").toString()
        );

        assertTrue(service.bacaData().isEmpty());
    }

    // Pengujian menyimpan dan membaca data
    @Test
    public void testSimpanDanBacaData() {

        TempatService service = new TempatService(
                folderSementara.resolve("tempat.csv").toString()
        );

        ArrayList<TempatFotocopy> daftar = new ArrayList<>();
        daftar.add(buatTempat());

        service.simpanData(daftar);

        ArrayList<TempatFotocopy> hasil = service.bacaData();

        assertEquals(1, hasil.size());
        assertEquals("Fotocopy A", hasil.get(0).getNama());
        assertEquals(200, hasil.get(0).getHargaHitamPutih());
    }

    // Pengujian menambahkan tempat fotocopy
    @Test
    public void testTambahTempat() {

        TempatService service = new TempatService(
                folderSementara.resolve("tambah.csv").toString()
        );

        service.tambahTempat(buatTempat());

        assertEquals(1, service.bacaData().size());
        assertEquals("Fotocopy A",
                service.bacaData().get(0).getNama());
    }

    // Pengujian mengubah data tempat fotocopy
    @Test
    public void testUbahTempat() {

        TempatService service = new TempatService(
                folderSementara.resolve("ubah.csv").toString()
        );

        service.tambahTempat(buatTempat());

        TempatFotocopy tempatBaru = new TempatFotocopy(
                "Fotocopy B",
                "Bandar Lampung",
                "08987654321",
                250,
                600,
                350
        );

        service.ubahTempat(0, tempatBaru);

        assertEquals("Fotocopy B",
                service.bacaData().get(0).getNama());
        assertEquals(250,
                service.bacaData().get(0).getHargaHitamPutih());
    }

    // Pengujian indeks perubahan yang tidak valid
    @Test
    public void testUbahTempatIndeksTidakValid() {

        TempatService service = new TempatService(
                folderSementara.resolve("ubah_invalid.csv").toString()
        );

        service.tambahTempat(buatTempat());

        service.ubahTempat(5, buatTempat());

        assertEquals(1, service.bacaData().size());
        assertEquals("Fotocopy A",
                service.bacaData().get(0).getNama());
    }

    // Pengujian menghapus tempat fotocopy
    @Test
    public void testHapusTempat() {

        TempatService service = new TempatService(
                folderSementara.resolve("hapus.csv").toString()
        );

        service.tambahTempat(buatTempat());

        service.hapusTempat(0);

        assertTrue(service.bacaData().isEmpty());
    }

    // Pengujian indeks penghapusan yang tidak valid
    @Test
    public void testHapusTempatIndeksTidakValid() {

        TempatService service = new TempatService(
                folderSementara.resolve("hapus_invalid.csv").toString()
        );

        service.tambahTempat(buatTempat());

        service.hapusTempat(5);

        assertEquals(1, service.bacaData().size());
    }
}