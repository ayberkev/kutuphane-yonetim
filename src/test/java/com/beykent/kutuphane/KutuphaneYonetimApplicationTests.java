package com.beykent.kutuphane;

import com.beykent.kutuphane.entity.Kitap;
import com.beykent.kutuphane.repository.KitapRepository;
import com.beykent.kutuphane.service.KitapService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.*;

/**
 * Entegrasyon testi — Spring context tam yüklenir
 */
@SpringBootTest
class KutuphaneYonetimApplicationTests {

    @Autowired
    private KitapService kitapService;

    @Autowired
    private KitapRepository kitapRepository;

    @Test
    void contextLoads() {
        // Spring context başarıyla yüklenebiliyor mu?
    }

    @Test
    void kitapKaydedilveGetirilebilmeli() {
        Kitap kitap = Kitap.builder()
                .ad("Test Kitabı")
                .yazar("Test Yazarı")
                .isbn("9990000000001")
                .yayinYili(2024)
                .kategori("Test")
                .stokAdedi(1)
                .oduncVerildi(false)
                .build();

        Kitap kaydedilen = kitapService.kaydet(kitap);
        assertThat(kaydedilen.getId()).isNotNull();

        var bulunan = kitapService.idIleGetir(kaydedilen.getId());
        assertThat(bulunan).isPresent();
        assertThat(bulunan.get().getAd()).isEqualTo("Test Kitabı");
    }

    @Test
    void aramaCalismali() {
        // DataLoader'ın yüklediği "Clean Code" kitabı bulunabilmeli
        var sonuclar = kitapService.ara("Clean");
        assertThat(sonuclar).isNotEmpty();
    }
}
