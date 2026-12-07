package com.mycompany.cetakdekat;

import com.mycompany.cetakdekat.model.TempatFotocopy;
import com.mycompany.cetakdekat.service.PerhitunganService;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PerhitunganServiceTest {

    private final PerhitunganService service = new PerhitunganService();

    private final TempatFotocopy tempat = new TempatFotocopy(
        "Fotocopy A",
        "Sekitar Universitas Lampung",
        "08123456789",
        200,
        500,
        300
    );

    @Test
    public void testAmbilHargaHitamPutih() {
        int hasil = service.ambilHarga(tempat, "Fotocopy Hitam Putih");

        assertEquals(200, hasil);
    }

    @Test
    public void testAmbilHargaWarna() {
        int hasil = service.ambilHarga(tempat, "Fotocopy Warna");

        assertEquals(500, hasil);
    }

    @Test
    public void testAmbilHargaCetakDokumen() {
        int hasil = service.ambilHarga(tempat, "Cetak Dokumen");

        assertEquals(300, hasil);
    }

    @Test
    public void testLayananTidakDikenal() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.ambilHarga(tempat, "Layanan Tidak Ada");
        });
    }

    @Test
    public void testTempatKosong() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.ambilHarga(null, "Fotocopy Hitam Putih");
        });
    }

    @Test
    public void testHitungTotalNormal() {
        long hasil = service.hitungTotal(200, 10);

        assertEquals(2000L, hasil);
    }

    @Test
    public void testJumlahLembarNol() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.hitungTotal(200, 0);
        });
    }

    @Test
    public void testJumlahLembarNegatif() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.hitungTotal(200, -5);
        });
    }

    @Test
    public void testHargaNegatif() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.hitungTotal(-200, 10);
        });
    }
}